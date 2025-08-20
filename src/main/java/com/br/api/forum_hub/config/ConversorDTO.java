package com.br.api.forum_hub.config;

import org.springframework.stereotype.Component;

import com.br.api.forum_hub.dto.SalvarTopicoDTO;
import com.br.api.forum_hub.dto.TopicoResponseDTO;
import com.br.api.forum_hub.dto.UsuarioDTO;
import com.br.api.forum_hub.dto.UsuarioResponseDTO;
import com.br.api.forum_hub.model.Topico;
import com.br.api.forum_hub.model.Usuario;

@Component
public class ConversorDTO {
	
	public Topico toEntity(SalvarTopicoDTO dto) {
		Topico topico = new Topico();
		topico.setTitulo(dto.titulo());
		topico.setMensagem(dto.mensagem());
		topico.setAutor(dto.autor());
		topico.setCurso(dto.curso());
		return topico;
	}
	
	public TopicoResponseDTO toDto(Topico topico) {
		return new TopicoResponseDTO(topico);
	}
	
	public Usuario toEntity(UsuarioDTO dto) {
		Usuario usuario = new Usuario();
		usuario.setNome(dto.nome());
		usuario.setEmail(dto.email());
		usuario.setSenha(dto.senha());
		return usuario;
	}
	
	public UsuarioResponseDTO toDto(Usuario usuario) {
		return new UsuarioResponseDTO(usuario);
	}
}
