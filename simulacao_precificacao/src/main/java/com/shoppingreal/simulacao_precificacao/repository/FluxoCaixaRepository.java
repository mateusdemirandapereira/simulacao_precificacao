package com.shoppingreal.simulacao_precificacao.repository;

import java.math.BigDecimal;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shoppingreal.simulacao_precificacao.enums.Caixa;
import com.shoppingreal.simulacao_precificacao.enums.Loja;
import com.shoppingreal.simulacao_precificacao.enums.Movimentacao;
import com.shoppingreal.simulacao_precificacao.enums.TipoRecebimento;
import com.shoppingreal.simulacao_precificacao.model.FluxoCaixa;
import com.shoppingreal.simulacao_precificacao.model.ResumoGeralDTO;
import com.shoppingreal.simulacao_precificacao.model.ResumoLojaDTO;

@Repository
public class FluxoCaixaRepository {

	private final JdbcTemplate jdbcTemplate;

	public FluxoCaixaRepository(@Qualifier("localDataSource") DataSource dataSource) {
		this.jdbcTemplate = new JdbcTemplate(dataSource);
	}

	public FluxoCaixa save(FluxoCaixa fluxoCaixa) {
		String sql = """
				
				INSERT INTO fluxo_caixa (data, loja, caixa,  movimentacao, tipo, valor, observacao)
				 VALUES (?, ?, ?, ?, ?, ?, ?)				
				""";

		jdbcTemplate.update(sql,
				fluxoCaixa.getData().toString(),
				fluxoCaixa.getLoja().name(),
				fluxoCaixa.getCaixa().name(),
				fluxoCaixa.getMovimentacao().name(),
				fluxoCaixa.getTipo().name(),
				fluxoCaixa.getValor(),
				fluxoCaixa.getObservacao());

		return fluxoCaixa;
	}

	public List<FluxoCaixa> findAll() {
		String sql = """
				SELECT id, data, loja, caixa, movimentacao, tipo, valor, observacao
				FROM fluxo_caixa
				ORDER BY data DESC, loja, id DESC
				""";
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			FluxoCaixa fc = new FluxoCaixa();
			fc.setId(rs.getLong("id"));
			fc.setData(rs.getDate("data").toLocalDate());
			fc.setLoja(Loja.valueOf(rs.getString("loja")));
			String caixaStr = rs.getString("caixa");
			
			if (caixaStr != null && !caixaStr.isBlank()) {
				
				fc.setCaixa(Caixa.valueOf(caixaStr));
			}
			
			fc.setMovimentacao(Movimentacao.valueOf(rs.getString("movimentacao")));
			fc.setTipo(TipoRecebimento.valueOf(rs.getString("tipo")));
			fc.setValor(rs.getBigDecimal("valor"));
			fc.setObservacao(rs.getString("observacao"));
			return fc;
		});
	}

	public ResumoGeralDTO buscarResumoGeral() {
		String sql = """
				SELECT
				    COALESCE(SUM(
				        CASE
				            WHEN movimentacao = 'ENTRADA' THEN ABS(valor)
				            ELSE 0
				        END
				    ), 0) AS total_entradas,
				    COALESCE(SUM(
				        CASE
				            WHEN movimentacao = 'RETIRADA' THEN ABS(valor)
				            ELSE 0
				        END
				    ), 0) AS total_retiradas
				FROM fluxo_caixa
				""";

		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
			BigDecimal entradas = BigDecimal.valueOf(rs.getDouble("total_entradas"));
			BigDecimal retiradas = BigDecimal.valueOf(rs.getDouble("total_retiradas"));
			BigDecimal saldo = entradas.subtract(retiradas);

			return new ResumoGeralDTO(entradas, retiradas, saldo);
		});
	}

	public void deleteById(Long id) {
		String sql = "DELETE FROM fluxo_caixa WHERE id = ?";
		jdbcTemplate.update(sql, id);
	}

	public FluxoCaixa update(FluxoCaixa fluxoCaixa) {
		String sql = """
				UPDATE fluxo_caixa
				SET data = ?, loja = ?, caixa = ?, movimentacao = ?, tipo = ?, valor = ?, observacao = ?
				WHERE id = ?
				""";

		jdbcTemplate.update(sql, 
				fluxoCaixa.getData().toString(),
				fluxoCaixa.getLoja().name(),
				fluxoCaixa.getCaixa().name(),
				fluxoCaixa.getMovimentacao().name(),
				fluxoCaixa.getTipo().name(),
				fluxoCaixa.getValor(),
				fluxoCaixa.getObservacao(),
				fluxoCaixa.getId());

		return fluxoCaixa;
	}

	public List<ResumoLojaDTO> buscarResumoPorLojasMesAtual() {
		String sql = """
				SELECT 
				    loja,
				    COALESCE(SUM(
				        CASE
				            WHEN movimentacao = 'ENTRADA' THEN ABS(valor)
				            ELSE 0
				        END
				    ), 0) AS total_entradas,
				    COALESCE(SUM(
				        CASE
				            WHEN movimentacao = 'RETIRADA' THEN ABS(valor)
				            ELSE 0
				        END
				    ), 0) AS total_retiradas
				FROM fluxo_caixa
				WHERE DATE_FORMAT(data, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')
				GROUP BY loja
				ORDER BY loja
				""";

		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			Loja loja = Loja.valueOf(rs.getString("loja"));
			BigDecimal entradas = BigDecimal.valueOf(rs.getDouble("total_entradas"));
			BigDecimal retiradas = BigDecimal.valueOf(rs.getDouble("total_retiradas"));
			BigDecimal saldo = entradas.subtract(retiradas);

			return new ResumoLojaDTO(loja, entradas, retiradas, saldo);
		});
	}

	public List<ResumoLojaDTO> buscarResumoPorLojasDiaAtual() {
		String sql = """
				SELECT
					loja,
					COALESCE(SUM(
						CASE
							WHEN movimentacao = 'ENTRADA' THEN ABS(valor)
							ELSE 0
						END
					), 0) AS total_entradas,
					COALESCE(SUM(
						CASE
							WHEN movimentacao = 'RETIRADA' THEN ABS(valor)
							ELSE 0
						END
					), 0) AS total_retiradas
				FROM fluxo_caixa
				WHERE data = CURDATE()
				GROUP BY loja
				ORDER BY loja
				""";

		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			Loja loja = Loja.valueOf(rs.getString("loja"));
			BigDecimal entradas = BigDecimal.valueOf(rs.getDouble("total_entradas"));
			BigDecimal retiradas = BigDecimal.valueOf(rs.getDouble("total_retiradas"));
			BigDecimal saldo = entradas.subtract(retiradas);

			return new ResumoLojaDTO(loja, entradas, retiradas, saldo);
		});
	}
}
