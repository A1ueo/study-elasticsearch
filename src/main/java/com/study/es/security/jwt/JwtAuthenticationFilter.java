package com.study.es.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtManager jwtManager;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
		String authorization = request.getHeader("Authorization");
		if (authorization == null || !authorization.startsWith("Bearer ")) {
			log.warn("========= 토큰이 없습니다. =========");
			filterChain.doFilter(request, response);
			return;
		}

		String token = authorization.split(" ")[1];

		try {
			Authentication authentication = jwtManager.getAuthentication(token);

			SecurityContextHolder.getContext().setAuthentication(authentication);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		filterChain.doFilter(request, response);
	}
}
