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

	public PrecificacaoDao(@Qualifier("localDataSource") DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public List<PrecificacaoModel> buscarTodasPorLoja(int loja) throws SQLException {

		String sql = "SELECT * FROM precificacao WHERE loja = ?";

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

	public Optional<PrecificacaoModel> buscarPorProduto(int loja, int codigoProduto) throws SQLException {

		String sql = "SELECT * FROM precificacao WHERE loja = ? AND codigo_produto = ?";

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
				INSERT INTO precificacao (
					loja, codigo_produto, preco_fabrica, ipi, outras_nf, imposto_retido, credito_icms,
					credito_pis_cofins, frete_deduzido, custo_contabil, juros_prazo_frete, juros_prazo_mercadoria,
					perdas, operacao_logistica, descarreto, funef, incentivo, custo_corrigido, preco_custo, data_precificacao
				) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				ON DUPLICATE KEY UPDATE
					preco_fabrica = VALUES(preco_fabrica),
					ipi = VALUES(ipi),
					outras_nf = VALUES(outras_nf),
					imposto_retido = VALUES(imposto_retido),
					credito_icms = VALUES(credito_icms),
					credito_pis_cofins = VALUES(credito_pis_cofins),
					frete_deduzido = VALUES(frete_deduzido),
					custo_contabil = VALUES(custo_contabil),
					juros_prazo_frete = VALUES(juros_prazo_frete),
					juros_prazo_mercadoria = VALUES(juros_prazo_mercadoria),
					perdas = VALUES(perdas),
					operacao_logistica = VALUES(operacao_logistica),
					descarreto = VALUES(descarreto),
					funef = VALUES(funef),
					incentivo = VALUES(incentivo),
					custo_corrigido = VALUES(custo_corrigido),
					preco_custo = VALUES(preco_custo),
					data_precificacao = VALUES(data_precificacao)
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
