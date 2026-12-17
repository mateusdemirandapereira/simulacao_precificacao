package com.shoppingreal.simulacao_precificacao.repository;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.sql.SQLException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shoppingreal.simulacao_precificacao.model.Produto;
import com.shoppingreal.simulacao_precificacao.model.PrecificacaoModel;
import com.shoppingreal.simulacao_precificacao.dao.PrecificacaoDao;
import java.math.BigDecimal;

@Repository
public class ProdutoRepository {

	private final JdbcTemplate jdbcTemplate;
	private final PrecificacaoDao precificacaoDao;

	public ProdutoRepository(JdbcTemplate jdbcTemplate, PrecificacaoDao precificacaoDao) {

		this.jdbcTemplate = jdbcTemplate;
		this.precificacaoDao = precificacaoDao;
	}

	public List<Produto> buscarProdutos(int loja, int grupoInicial, int grupoFinal) {

		Map<Integer, BigDecimal> custosSalvos = new HashMap<>();

		try {

			List<PrecificacaoModel> precificacoes = precificacaoDao.buscarTodasPorLoja(loja);

			for (PrecificacaoModel precificacao : precificacoes) {

				custosSalvos.put(precificacao.getCodigoProduto(), precificacao.getPrecoCusto());
			}

		} catch (SQLException e) {

			throw new RuntimeException("Erro ao consultar precificacoes no banco local.", e);
		}

		String sql = "select\n" + "	prd.no as codigo,\n" + "    left(prd.name, length(prd.name) - 2) as descricao,\n"
				+ "    (prp.cost/10000) as custo,\n" + "    (stk.qtty_varejo/1000) as estoque,\n"
				+ "    (prp.icm/100) as icms,\n" + "    (prp.pis/100) + (prp.finsoc/100) as pisCofins,\n"
				+ "    (prp.adv/100) + (prp.adm/100) as csllIrpj,\n" + "    (prp.refpdel2/100) as operacional,\n"
				+ "    (prp.profit/100) as margemBruta,\n" + "    (prp.refprice/100) as precoOriginal,\n"
				+ "    prd.clno as grupo\n" + "    from prd inner join prp on(prd.no = prp.prdno)\n"
				+ "		inner join stk on(prd.no = stk.prdno and prp.storeno = stk.storeno)\n"
				+ "        where prp.storeno = ? and stk.qtty_varejo > 0 and prd.clno between ? and ?; ";

		return this.jdbcTemplate.query(sql, (rs, rowNum) -> {

			int codigo = Integer.parseInt(rs.getString("codigo").trim());
			BigDecimal custoOriginal = rs.getBigDecimal("custo");

			BigDecimal custoSalvo = custosSalvos.get(codigo);

			BigDecimal custoFinal = custoSalvo != null ? custoSalvo : custoOriginal;

			Produto produto = new Produto(codigo, rs.getString("descricao"), custoFinal, rs.getInt("estoque"),
					rs.getBigDecimal("precoOriginal"), new BigDecimal("8.00"), rs.getBigDecimal("margemBruta"),
					rs.getBigDecimal("icms"), rs.getBigDecimal("pisCofins"), rs.getBigDecimal("csllIrpj"),
					rs.getBigDecimal("operacional"), rs.getInt("grupo"));

			return produto;

		}, loja, grupoInicial, grupoFinal);
	}

	public List<Produto> buscarProduto(int loja, int codigo) {

		Map<Integer, BigDecimal> custosSalvos = new HashMap<>();

		try {

			precificacaoDao.buscarPorProduto(loja, codigo).ifPresent(
					precificacao -> custosSalvos.put(precificacao.getCodigoProduto(), precificacao.getPrecoCusto()));

		} catch (SQLException e) {

			throw new RuntimeException("Erro ao consultar precificacoes no banco local", e);

		}

		String sql = "select\n" + "	prd.no as codigo,\n" + "    left(prd.name, length(prd.name) - 2) as descricao,\n"
				+ "    (prp.cost/10000) as custo,\n" + "    (prp.icm/100) as icms,\n"
				+ "    (prp.pis/100) + (prp.finsoc/100) as pisCofins,\n"
				+ "    (prp.adv/100) + (prp.adm/100) as csllIrpj,\n" + "    (prp.refpdel2/100) as operacional,\n"
				+ "    (prp.profit/100) as margemBruta,\n" + "    (prp.refprice/100) as precoOriginal,\n"
				+ "    (stk.qtty_varejo/1000) as estoque,\n" + "    prd.clno as grupo\n"
				+ "    from prd inner join prp on(prd.no = prp.prdno)\n"
				+ "		inner join stk on(prd.no = stk.prdno and prp.storeno = stk.storeno)\n"
				+ "        where prp.storeno = ? and stk.qtty_varejo > 0 and prd.no = ?; ";

		return this.jdbcTemplate.query(sql, (rs, rowNum) -> {

			int codigoProduto = Integer.parseInt(rs.getString("codigo").trim());
			BigDecimal custoOriginal = rs.getBigDecimal("custo");
			BigDecimal custoSalvo = custosSalvos.get(codigoProduto);
			BigDecimal custoFinal = custoSalvo != null ? custoSalvo : custoOriginal;

			Produto produto = new Produto(codigoProduto, rs.getString("descricao"), custoFinal, rs.getInt("estoque"),
					rs.getBigDecimal("precoOriginal"), new BigDecimal("8.00"), rs.getBigDecimal("margemBruta"),
					rs.getBigDecimal("icms"), rs.getBigDecimal("pisCofins"), rs.getBigDecimal("csllIrpj"),
					rs.getBigDecimal("operacional"), rs.getInt("grupo"));

			return produto;
		}, loja, codigo);
	}

	public List<PrecificacaoModel> buscarProdutoParaPrecificacao(int loja, int codigo) {

		String sql = """
									select
									prp.storeno as loja,
									prp.prdno as codigoProduto,
									prp.fob/10000 as precoFabrica,
									prp.ipi/100 as ipi,
									prp.package/100 as outrasNF,
									prp.costdel3/100 as impostoRetido,
									prp.dicm/100 as creditoIcms,
									prp.auxLong4/100 as creditoPisCofins,
									prp.freight/100 as freteDeduzido,
									(prp.fob/10000) *
									  (1 + (prp.ipi + prp.package + prp.costdel3 + prp.dicm + prp.auxLong4 + prp.freight) / 10000) as custoContabil,
									prp.jppf/100 as jurosPorPrazoFrete,
									prp.jppm/100 as jurosPrazoMercadoria,
									prp.Loss/100 as perdas,
									prp.costdel1/100 as operacaoLogistica,
									prp.costdel2/100 as descarreto,
									(((prp.fob/10000) * (1 + ((prp.ipi/100) + (prp.costdel3/100) + (prp.dicm/100) + (prp.freight/100) +  (prp.auxLong4/100) + (prp.package/100)) / 100))
				                           * (1 + ((prp.loss/100) + (prp.costdel1/100) + (prp.costdel2/100)) /100)
				                           + ((((prp.fob/10000) / 100 * (prp.dicm/100)) + ((prp.fob/10000) * (1 + ((prp.ipi/100) + (prp.costdel3/100) + (prp.dicm/100) + (prp.freight/100) +  (prp.auxLong4/100) + (prp.package/100) ) / 100)))
				                           / 100 * (prp.jppm/100)) + ((prp.fob/10000) / 100 * (prp.freight/100)) / 100 * (prp.jppf/100)) as custoCorrigido,
				                    (prp.cost/10000) as precoCusto,
				                    date_format(prp.costlu, "%Y-%m-%d") as data,
				                    prp.icm/100 as icms,
									prp.pis/100 as pis,
									prp.finsoc/100 as cofins,
									prp.comm/100 as iss,
									prp.adv/100 as csll,
									prp.adm/100 as irpj,
									prp.refpdel1/100 as comissoes,
									prp.refpdel2/100 as despesasFixas,
									prp.refpdel3/100 as outrasDespesas,
									(prp.cost/10000) / (1- ((prp.icm + prp.pis + prp.finsoc + prp.comm + prp.adv + prp.adm
									+ prp.refpdel1 + prp.refpdel2 + prp.refpdel3) / 10000)) as precoMinimoVenda,
									(prp.profit/100) as margem,
									(prp.cost/10000) / (1- ((prp.icm + prp.pis + prp.finsoc + prp.comm + prp.adv + prp.adm
									+ prp.refpdel1 + prp.refpdel2 + prp.refpdel3 + prp.profit) / 10000)) as precoRefSugerido,
									(prp.cost/10000) / (1- ((prp.icm + prp.pis + prp.finsoc + prp.comm + prp.adv + prp.adm
									+ prp.refpdel1 + prp.refpdel2 + prp.refpdel3 + prp.profit) / 10000)) as precoReferencia,
									(prp.cost/10000) / (1- ((prp.icm + prp.pis + prp.finsoc + prp.comm + prp.adv + prp.adm
									+ prp.refpdel1 + prp.refpdel2 + prp.refpdel3 + prp.profit) / 10000)) as novoPreco,
									date_format(prp.rplu, "%Y-%m-%d") as dataEfetivacao,
									prp.sp_atacado_mult/100 as percentualAtacado,
									prp.sp_atacado / 100 as precoAtacado,
									date_format(prp.sp_atacado_lu, "%Y-%m-%d") as dataAtualizacao
									from prp where prp.prdno = ? and prp.storeno = ?
								""";

		return this.jdbcTemplate.query(sql, (rs, rowNum) -> {

			PrecificacaoModel model = new PrecificacaoModel();

			
			model.setLoja(Integer.parseInt(rs.getString("loja").trim()));
			model.setCodigoProduto(Integer.parseInt(rs.getString("codigoProduto").trim()));
			model.setPrecoFabrica(rs.getBigDecimal("precoFabrica"));
			model.setIpi(rs.getBigDecimal("ipi"));
			model.setOutrasNF(rs.getBigDecimal("outrasNF"));
			model.setImpostoRetido(rs.getBigDecimal("impostoRetido"));
			model.setCreditoIcms(rs.getBigDecimal("creditoIcms"));
			model.setCreditoPisCofins(rs.getBigDecimal("creditoPisCofins"));
			model.setFreteDeduzido(rs.getBigDecimal("freteDeduzido"));
			model.setCustoContabil(rs.getBigDecimal("custoContabil"));
			model.setJurosPrazoFrete(rs.getBigDecimal("jurosPorPrazoFrete"));
			model.setJurosPrazoMercadoria(rs.getBigDecimal("jurosPrazoMercadoria"));
			model.setPerdas(rs.getBigDecimal("perdas"));
			model.setOperacaoLogistica(rs.getBigDecimal("operacaoLogistica"));
			model.setDescarreto(rs.getBigDecimal("descarreto"));
			model.setCustoCorrigido(rs.getBigDecimal("custoCorrigido"));
			model.setPrecoCusto(rs.getBigDecimal("precoCusto"));
			model.setIcmsSaida(rs.getBigDecimal("icms"));
			model.setPis(rs.getBigDecimal("pis"));
			model.setCofins(rs.getBigDecimal("cofins"));
			model.setIss(rs.getBigDecimal("iss"));
			model.setCsll(rs.getBigDecimal("csll"));
			model.setIrpj(rs.getBigDecimal("irpj"));
			model.setComissoes(rs.getBigDecimal("comissoes"));
			model.setDespesasFixas(rs.getBigDecimal("despesasFixas"));
			model.setOutrasDespesas(rs.getBigDecimal("outrasDespesas"));
			model.setPrecoMinimoVenda(rs.getBigDecimal("precoMinimoVenda"));
			model.setMargemBruta(rs.getBigDecimal("margem"));
			model.setPrecoRefSugerido(rs.getBigDecimal("precoRefSugerido"));
			model.setPrecoReferencia(rs.getBigDecimal("precoReferencia"));
			model.setNovoPreco(rs.getBigDecimal("novoPreco"));
			model.setPercentualAtacado(rs.getBigDecimal("percentualAtacado"));
			model.setPrecoAtacado(rs.getBigDecimal("precoAtacado"));
			

			DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("yyyy-MM-dd");

			LocalDate data = LocalDate.parse(rs.getString("data"), formatoData);
			model.setDataPrecificacao(data);
			
			LocalDate dataEfetivacao = LocalDate.parse(rs.getString("dataEfetivacao"), formatoData);
			model.setDataEfetivacao(dataEfetivacao);
			
			
			LocalDate dataAtualizacao = LocalDate.parse(rs.getString("dataAtualizacao"), formatoData);
			
			model.setDataAtualizacao(dataAtualizacao);
			

			return model;

		}, codigo, loja);

	}

}
