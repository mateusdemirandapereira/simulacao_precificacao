package com.shoppingreal.simulacao_precificacao.service;


import java.util.List;

import org.springframework.stereotype.Service;
import com.shoppingreal.simulacao_precificacao.model.FluxoCaixa;
import com.shoppingreal.simulacao_precificacao.model.ResumoGeralDTO;
import com.shoppingreal.simulacao_precificacao.repository.FluxoCaixaRepository;



@Service
public class FluxoCaixaService {

    private final FluxoCaixaRepository fluxoCaixaRepository;

    public FluxoCaixaService(FluxoCaixaRepository fluxoCaixaRepository) {
        this.fluxoCaixaRepository = fluxoCaixaRepository;
    }

   
    public FluxoCaixa salvar(FluxoCaixa lancamento) {

        return fluxoCaixaRepository.save(lancamento);
    }
    
    
    public List<FluxoCaixa> listaTodos() {
    	
    	return fluxoCaixaRepository.findAll();
    }
    
    
    public ResumoGeralDTO obeterResumoGeral() {
    	
    	return fluxoCaixaRepository.buscarResumoGeral();
    }
}
