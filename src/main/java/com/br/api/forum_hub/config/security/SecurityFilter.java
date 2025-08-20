package com.br.api.forum_hub.config.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.br.api.forum_hub.model.Usuario;
import com.br.api.forum_hub.repository.IUsuarioRepository;
import com.br.api.forum_hub.service.TokenService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter {

	private final TokenService tokenService;
	private final IUsuarioRepository repository;
	
	public SecurityFilter(TokenService tokenService, IUsuarioRepository repository) {
		this.tokenService = tokenService;
		this.repository = repository;
	}
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain) throws ServletException, IOException {
		
		if (isPublicEndpoint(request.getRequestURI())) {
			filterChain.doFilter(request, response);
			return;
		}
		
		var tokenJwt = recuperarToken(request);
		
		if (tokenJwt == null) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token não fornecido");
			return;
		}
		
		try {
			var subject = tokenService.getSubject(tokenJwt);
			var usuario = repository.findByEmail(subject)
					.orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
				
			var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
			SecurityContextHolder.getContext().setAuthentication(authentication);
			filterChain.doFilter(request, response);
		} catch (RuntimeException e) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, e.getMessage());
		}
	}

	private boolean isPublicEndpoint(String requestURI) {
		return requestURI.equals("/auth/login") ||
	           requestURI.equals("/auth/cadastrar") ||
	           requestURI.equals("/topicos") ||
	           requestURI.startsWith("/topicos?");
	}

	private String recuperarToken(HttpServletRequest request) {
		var authorizationHeader = request.getHeader("Authorization");
		if (authorizationHeader != null) {
			return authorizationHeader.replace("Bearer ", "").trim();
		}
		return null;
	}
}
