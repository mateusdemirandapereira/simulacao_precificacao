package com.shoppingreal.simulacao_precificacao.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.shoppingreal.simulacao_precificacao.model.PrecificacaoModel;




@Repository 
public class PrecificacaoDao {

    private final DataSource dataSource;

    public PrecificacaoDao(@Qualifier("sqliteDataSource") DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    
    public List<PrecificacaoModel> buscarTodasPorLoja(int loja) throws SQLException {
    	
    	String sql = """
    				select * from precificacao where precificacao.loja = ?""";
    	
    	List<PrecificacaoModel> precificacoes = new ArrayList<>();
    	
    	try (Connection conexao = dataSource.getConnection();
    			PreparedStatement statement = conexao.prepareStatement(sql)) {
    		
    		statement.setInt(1, loja);
    		
    		try (ResultSet rs = statement.executeQuery()) {
    			
    			while (rs.next()) {
    				
    				precificacoes.add(mapearPrecificacao(rs));
    			}
    			
    		}
    	}
    	
    	return precificacoes;
    }
    
    public Optional<PrecificacaoModel> buscarPorProduto(
    		int loja, int codigoProduto) throws SQLException {
    	
    	String sql = """ 
    			select * from precificacao where precificacao.loja = ? and precificacao.codigo_produto = ?""";
    	
    	try (Connection conexao = dataSource.getConnection();
    			PreparedStatement statement = conexao.prepareStatement(sql)) {
    		
    		statement.setInt(1, loja);
    		statement.setInt(2, codigoProduto);
    		
    		try (ResultSet rs = statement.executeQuery()) {
    			
    			if (rs.next()) {
    				
    				return Optional.of(mapearPrecificacao(rs));
    			}
    		}
    	}
    	
    	return Optional.empty();
    }
    
    
    private PrecificacaoModel mapearPrecificacao(ResultSet rs) throws SQLException {
    	
        PrecificacaoModel model = new PrecificacaoModel();

        model.setLoja(rs.getInt("loja"));
        model.setCodigoProduto(rs.getInt("codigo_produto"));
        model.setPrecoCusto(rs.getBigDecimal("preco_custo"));
        
        return model;
    }


    public void salvar(PrecificacaoModel precificacao) throws SQLException {

        String sql = """
            insert into precificacao(
            loja, codigo_produto, preco_fabrica, ipi, outras_nf, imposto_retido, credito_icms,
            credito_pis_cofins, frete_deduzido, custo_contabil, juros_prazo_frete, juros_prazo_mercadoria,
            perdas, operacao_logistica, descarreto, funef, incentivo, custo_corrigido, preco_custo, data_precificacao
            ) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
             
            on conflict (loja, codigo_produto)
            do update set

            preco_fabrica = excluded.preco_fabrica,
            ipi = excluded.ipi,
            outras_nf = excluded.outras_nf,
            imposto_retido = excluded.imposto_retido,
            credito_icms = excluded.credito_icms,
            credito_pis_cofins = excluded.credito_pis_cofins,
            frete_deduzido = excluded.frete_deduzido,
            custo_contabil = excluded.custo_contabil,
            juros_prazo_frete = excluded.juros_prazo_frete,
            juros_prazo_mercadoria = excluded.juros_prazo_mercadoria,
            perdas = excluded.perdas,
            operacao_logistica = excluded.operacao_logistica,
            descarreto = excluded.descarreto,
            funef = excluded.funef,
            incentivo = excluded.incentivo,
            custo_corrigido = excluded.custo_corrigido,
            preco_custo = excluded.preco_custo,
            data_precificacao = excluded.data_precificacao
        """;

        try (Connection conexao = dataSource.getConnection();
             PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, precificacao.getLoja());
            statement.setInt(2, precificacao.getCodigoProduto());

            statement.setBigDecimal(3, precificacao.getPrecoFabrica());
            statement.setBigDecimal(4, precificacao.getIpi());
            statement.setBigDecimal(5, precificacao.getOutrasNF());
            statement.setBigDecimal(6, precificacao.getImpostoRetido());
            statement.setBigDecimal(7, precificacao.getCreditoIcms());
            statement.setBigDecimal(8, precificacao.getCreditoPisCofins());
            statement.setBigDecimal(9, precificacao.getFreteDeduzido());
            statement.setBigDecimal(10, precificacao.getCustoContabil());
            statement.setBigDecimal(11, precificacao.getJurosPrazoFrete());
            statement.setBigDecimal(12, precificacao.getJurosPrazoMercadoria());
            statement.setBigDecimal(13, precificacao.getPerdas());
            statement.setBigDecimal(14, precificacao.getOperacaoLogistica());
            statement.setBigDecimal(15, precificacao.getDescarreto());
            statement.setBigDecimal(16, precificacao.getFunef());
            statement.setBigDecimal(17, precificacao.getIncentivo());
            statement.setBigDecimal(18, precificacao.getCustoCorrigido());
            statement.setBigDecimal(19, precificacao.getPrecoCusto());

            Date data = precificacao.getDataPrecificacao() != null ?
                    Date.valueOf(precificacao.getDataPrecificacao()) : null;

            statement.setDate(20, data);

            statement.executeUpdate();
        }
    }

  

}
