package com.shoppingreal.simulacao_precificacao.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.shoppingreal.simulacao_precificacao.model.PrecificacaoModel;
import com.shoppingreal.simulacao_precificacao.service.PrecificacaoService;

@RestController
@RequestMapping("/api/precificacoes")
public class PrecificacaoController {
	
	private final PrecificacaoService precificacaoService;
	
	public PrecificacaoController(PrecificacaoService precificacaoService) {
		
		this.precificacaoService = precificacaoService;
	}
	
	@PostMapping
	public ResponseEntity<String> salvar(
			@RequestBody PrecificacaoModel precificacao
			) {
		
		precificacaoService.salvar(precificacao);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Precificação salva com sucesso!");
	}

}
