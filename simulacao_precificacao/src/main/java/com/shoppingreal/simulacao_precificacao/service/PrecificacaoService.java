package com.shoppingreal.simulacao_precificacao.service;

import org.springframework.stereotype.Service;

import com.shoppingreal.simulacao_precificacao.dao.PrecificacaoDao;
import com.shoppingreal.simulacao_precificacao.model.PrecificacaoModel;

import java.sql.SQLException;


@Service
public class PrecificacaoService {
	
	
	private final PrecificacaoDao precificacaoDao;
	
	public PrecificacaoService(PrecificacaoDao precificacaoDao) {
		
		this.precificacaoDao = precificacaoDao;
	}
	
	
	public void salvar(PrecificacaoModel precificacao) {
		
		
		if (precificacao == null) {
			
			throw new IllegalArgumentException("Os dados da precificação não foram informados.");
		}
		
		if (precificacao.getLoja() == null || precificacao.getLoja() <= 0) {
			
			throw new IllegalArgumentException("Informe um loja valida.");
			
			
		}
		
		
		if (precificacao.getCodigoProduto() == null || precificacao.getCodigoProduto() <= 0) {
			
			throw new IllegalArgumentException("Informe um codigo de produto valido.");
		}
		
		try {
			
			precificacaoDao.salvar(precificacao);
		} catch(SQLException e) {
			
			throw new IllegalStateException("Erro ao salvar a precificação no SQLite.", e);
			
		}
		
		
	}
	
	

}













