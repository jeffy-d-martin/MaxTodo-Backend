package com.jeffy.MaxTodo.security;

import com.jeffy.MaxTodo.entity.AuthIdentity;
import com.jeffy.MaxTodo.entity.User;
import com.jeffy.MaxTodo.repository.AuthIdentityRepository;
import com.jeffy.MaxTodo.repository.UserRepository;
import com.jeffy.MaxTodo.security.jwt.JwtUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final AuthIdentityRepository authIdentityRepository;
    private final OAuth2AuthorizedClientService authorizedClientService;
    private final JwtUtils jwtUtils;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException, ServletException {

        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = oauthToken.getPrincipal();

        String registrationId = oauthToken.getAuthorizedClientRegistrationId(); // "google"
        String provider = registrationId.toUpperCase();
        String providerUserId = oAuth2User.getAttribute("sub");
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        // Load Google's OAuth2 tokens
        OAuth2AuthorizedClient client = authorizedClientService.loadAuthorizedClient(
                registrationId,
                oauthToken.getName()
        );

        String accessToken = (client != null && client.getAccessToken() != null)
                ? client.getAccessToken().getTokenValue() : null;
        Instant expiresAt = (client != null && client.getAccessToken() != null)
                ? client.getAccessToken().getExpiresAt() : null;
        String refreshToken = (client != null && client.getRefreshToken() != null)
                ? client.getRefreshToken().getTokenValue() : null;

        // 1. Find or create User with null password
        User user = userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = User.builder()
                    .userName(name)
                    .email(email)
                    .password(null)
                    .build();
            return userRepository.save(newUser);
        });

        // 2. Insert or update auth_identity record
        AuthIdentity identity = authIdentityRepository
                .findByProviderAndProviderUserId(provider, providerUserId)
                .orElseGet(() -> AuthIdentity.builder()
                        .provider(provider)
                        .providerUserId(providerUserId)
                        .user(user)
                        .build());

        identity.setAccessToken(accessToken);
        identity.setTokenExpiresAt(expiresAt);
        if (refreshToken != null) {
            identity.setRefreshToken(refreshToken);
        }
        authIdentityRepository.save(identity);

        // 3. Issue your app's JWT and redirect to frontend
        String jwt = jwtUtils.generateToken(user.getEmail());
        String redirectUrl = "https://maxtodo.vercel.app/?token=" + jwt;
        getRedirectStrategy().sendRedirect(request, response, redirectUrl);
    }
}