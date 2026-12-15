package com.shoppingreal.simulacao_precificacao.repository;

import java.math.BigDecimal;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shoppingreal.simulacao_precificacao.enums.Loja;
import com.shoppingreal.simulacao_precificacao.enums.Movimentacao;
import com.shoppingreal.simulacao_precificacao.enums.TipoRecebimento;
import com.shoppingreal.simulacao_precificacao.model.FluxoCaixa;
import com.shoppingreal.simulacao_precificacao.model.ResumoGeralDTO;

@Repository
public class FluxoCaixaRepository {

    private final JdbcTemplate jdbcTemplate;

    public FluxoCaixaRepository(@Qualifier("sqliteDataSource") DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public FluxoCaixa save(FluxoCaixa fluxoCaixa) {
        String sql = "INSERT INTO fluxo_caixa (data, loja, movimentacao, tipo, valor) VALUES (?, ?, ?, ?, ?)";
        
        
        jdbcTemplate.update(sql,
            fluxoCaixa.getData().toString(),
            fluxoCaixa.getLoja(),
            fluxoCaixa.getMovimentacao(),
            fluxoCaixa.getTipo().name(),
            fluxoCaixa.getValor()
        );
              
        
        return fluxoCaixa;
    }

    public List<FluxoCaixa> findAll() {
        String sql = """
        		SELECT id, data,loja, movimentacao, tipo, valor 
        		FROM fluxo_caixa order by data desc,loja, id desc
        		 """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            FluxoCaixa fc = new FluxoCaixa();
            fc.setId(rs.getLong("id"));
            fc.setData(java.time.LocalDate.parse(rs.getString("data")));
            fc.setLoja(Loja.valueOf(rs.getString("loja")));
            fc.setMovimentacao(Movimentacao.valueOf(rs.getString("movimentacao")));
            fc.setTipo(TipoRecebimento.valueOf(rs.getString("tipo")));
            fc.setValor(rs.getBigDecimal("valor"));
            return fc;
        });
    }
    
    
    public ResumoGeralDTO buscarResumoGeral() {
    	
    	String sql = """
    		    select 
    		        coalesce(sum(
    		            case
    		                when movimentacao = 'ENTRADA' then abs(valor)
    		                else 0
    		            end
    		        ), 0) as total_entradas,
    		        coalesce(sum(
    		            case
    		                when movimentacao = 'RETIRADA' then abs(valor)
    		                else 0
    		            end
    		        ), 0) as total_retiradas
    		    from fluxo_caixa
    		    """;

    	
    	
    	return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
    			BigDecimal entradas = BigDecimal.valueOf(rs.getDouble("total_entradas"));
    			BigDecimal retiradas = BigDecimal.valueOf(rs.getDouble("total_retiradas"));
    			BigDecimal saldo = entradas.subtract(retiradas);
    			
    			return new ResumoGeralDTO(entradas, retiradas, saldo);
    		
    	});
    }
    
    
    
}
