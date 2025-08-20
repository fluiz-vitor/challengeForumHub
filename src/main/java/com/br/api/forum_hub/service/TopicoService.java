package com.br.api.forum_hub.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.br.api.forum_hub.config.ConversorDTO;
import com.br.api.forum_hub.config.exception.TopicoNaoEncontradoException;
import com.br.api.forum_hub.dto.ListagemTopicoDTO;
import com.br.api.forum_hub.dto.SalvarTopicoDTO;
import com.br.api.forum_hub.dto.TopicoResponseDTO;
import com.br.api.forum_hub.model.Topico;
import com.br.api.forum_hub.repository.ITopicoRepository;

import jakarta.validation.Valid;

@Service
public class TopicoService {
	
	private final ITopicoRepository repository;
	private final ConversorDTO conversorDTO;

	public TopicoService(ITopicoRepository topicoRepository, ConversorDTO conversorDTO) {
		this.repository = topicoRepository;
		this.conversorDTO = conversorDTO;
	}

	public TopicoResponseDTO salvarTopico(SalvarTopicoDTO salvarTopicoDTO) {
		Topico topico = conversorDTO.toEntity(salvarTopicoDTO);
		Topico topicoSalvo = repository.save(topico);
		return conversorDTO.toDto(topicoSalvo);
	}
	
	public Page<ListagemTopicoDTO> listarTopico(Pageable paginacao) {
		return repository.findAll(paginacao).map(ListagemTopicoDTO::new);
	}
	
	public Optional<ListagemTopicoDTO> listarTopicoId(Long id) {
		return repository.findById(id)
				.map(topico -> new ListagemTopicoDTO(
						topico.getId(),
						topico.getTitulo(), 
						topico.getMensagem(), 
						topico.getDataCriacao(), 
						topico.getStatus(), 
						topico.getAutor(), 
						topico.getCurso()));
	}

	public TopicoResponseDTO atualizarTopico(Long id, @Valid SalvarTopicoDTO salvarTopicoDTO) {
		Topico topico = repository.findById(id)
				.orElseThrow(() -> new TopicoNaoEncontradoException("Tópico não foi encontrado!"));
		
		topico.setTitulo(salvarTopicoDTO.titulo());
		topico.setMensagem(salvarTopicoDTO.mensagem());
		topico.setAutor(salvarTopicoDTO.autor());
		topico.setCurso(salvarTopicoDTO.curso());
		
		Topico topicoSalvo = repository.save(topico);
		return conversorDTO.toDto(topicoSalvo);
	}
	
	public void excluirTopico(Long id) {
		if (!repository.existsById(id)) {
			throw new TopicoNaoEncontradoException("Tópico não encontrado!");
		}
		repository.deleteById(id);
	}
}
