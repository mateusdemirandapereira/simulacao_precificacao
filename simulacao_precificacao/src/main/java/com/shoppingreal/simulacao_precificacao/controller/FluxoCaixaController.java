package com.shoppingreal.simulacao_precificacao.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shoppingreal.simulacao_precificacao.service.FluxoCaixaService;
import com.shoppingreal.simulacao_precificacao.model.FluxoCaixa;
import com.shoppingreal.simulacao_precificacao.model.ResumoGeralDTO;
import com.shoppingreal.simulacao_precificacao.model.ResumoLojaDTO;

@RestController
@RequestMapping("/api/fluxo-caixa")
public class FluxoCaixaController {

    private final FluxoCaixaService fluxoCaixaService;

    public FluxoCaixaController(FluxoCaixaService fluxoCaixaService) {
        this.fluxoCaixaService = fluxoCaixaService;
    }

    @PostMapping
    public ResponseEntity<FluxoCaixa> salvar(@RequestBody FluxoCaixa lancamento) {

        FluxoCaixa salvo = fluxoCaixaService.salvar(lancamento);

        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
    
    
    @GetMapping
    public ResponseEntity<List<FluxoCaixa>> listarTodos() {
    	
    	List<FluxoCaixa> lancamento = fluxoCaixaService.listaTodos();
    	
    	return ResponseEntity.ok(lancamento);
    }
    
    
    @GetMapping("/resumo-geral")
    public ResponseEntity<ResumoGeralDTO> obterResumoGeral() {
    	
    	ResumoGeralDTO resumo = fluxoCaixaService.obterResumoGeral();
    	
    	return ResponseEntity.ok(resumo);
    	
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<FluxoCaixa> atualizar(@PathVariable Long id, @RequestBody FluxoCaixa fluxoCaixa) {
        FluxoCaixa atualizado = fluxoCaixaService.atualizar(id, fluxoCaixa);
        return ResponseEntity.ok(atualizado);
    }

	@DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
    	fluxoCaixaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
	
	
	@GetMapping("/resumo-lojas")
	public ResponseEntity<List<ResumoLojaDTO>> obterResumoPorLojasMesAtual() {
		
		return ResponseEntity.ok(fluxoCaixaService.obterResumoPorLojasMesAtual());
	}
	
	
	@GetMapping("/resumo-lojas-diario")
	public ResponseEntity<List<ResumoLojaDTO>> obterResumoLojasDiaAtual() {
		
		return ResponseEntity.ok(fluxoCaixaService.obterResumoPorLojaDiaAtual());
	}

    
    
}











