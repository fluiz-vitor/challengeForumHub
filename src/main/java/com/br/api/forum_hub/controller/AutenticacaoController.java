package com.br.api.forum_hub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.br.api.forum_hub.dto.AutenticacaoDTO;
import com.br.api.forum_hub.dto.DadosTokenDTO;
import com.br.api.forum_hub.dto.UsuarioDTO;
import com.br.api.forum_hub.dto.UsuarioResponseDTO;
import com.br.api.forum_hub.model.Usuario;
import com.br.api.forum_hub.service.AutenticacaoService;
import com.br.api.forum_hub.service.TokenService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("auth")
public class AutenticacaoController {
	
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;
	private final AutenticacaoService autenticacaoService;
	
	public AutenticacaoController(
			AuthenticationManager authenticationManager,
			TokenService tokenService,
			AutenticacaoService autenticacaoService) {
		this.authenticationManager = authenticationManager;
		this.tokenService = tokenService;
		this.autenticacaoService = autenticacaoService;
	}
	
	@PostMapping("/cadastrar")
	@Transactional
	public ResponseEntity<UsuarioResponseDTO> cadastrar(
			@RequestBody @Valid UsuarioDTO dto, 
			UriComponentsBuilder uriBuilder) {
		
		UsuarioResponseDTO usuarioCadastrado = autenticacaoService.cadastrar(dto);
		
		var uri = uriBuilder.path("/auth/{id}").buildAndExpand(usuarioCadastrado.id());
		return ResponseEntity.created(uri.toUri()).body(usuarioCadastrado);
	}

	@PostMapping("/login")
	public ResponseEntity<DadosTokenDTO> efetuarLogin(@RequestBody @Valid AutenticacaoDTO dto) {
		var authenticationToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
		
		try {
			var authentication = authenticationManager.authenticate(authenticationToken);
			var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());
			
			return ResponseEntity.ok(new DadosTokenDTO(tokenJWT));
		} catch (AuthenticationException e) {
			return ResponseEntity.status(403).build();
		}
	}
}
