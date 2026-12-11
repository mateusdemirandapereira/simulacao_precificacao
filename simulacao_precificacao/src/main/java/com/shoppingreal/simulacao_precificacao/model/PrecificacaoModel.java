package com.shoppingreal.simulacao_precificacao.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PrecificacaoModel {

	private Integer loja;
	private Integer codigoProduto;

	private BigDecimal precoFabrica;
	private BigDecimal ipi;
	private BigDecimal outrasNF;
	private BigDecimal impostoRetido;
	private BigDecimal creditoIcms;
	private BigDecimal creditoPisCofins;
	private BigDecimal freteDeduzido;

	private BigDecimal custoContabil;
	private BigDecimal jurosPrazoFrete;
	private BigDecimal jurosPrazoMercadoria;
	private BigDecimal perdas;
	private BigDecimal operacaoLogistica;
	private BigDecimal descarreto;
	private BigDecimal funef;
	private BigDecimal incentivo;
	private BigDecimal custoCorrigido;
	private BigDecimal precoCusto;

	private LocalDate dataPrecificacao;

	private BigDecimal icmsSaida;
	private BigDecimal pis;
	private BigDecimal cofins;
	private BigDecimal iss;
	private BigDecimal csll;
	private BigDecimal irpj;
	private BigDecimal comissoes;
	private BigDecimal despesasFixas;
	private BigDecimal outrasDespesas;
	private BigDecimal precoMinimoVenda;
	private BigDecimal margemBruta;
	private BigDecimal precoRefSugerido;
	private BigDecimal precoReferencia;
	private BigDecimal novoPreco;
	private BigDecimal percentualAtacado;
	private BigDecimal precoAtacado;
	private LocalDate dataEfetivacao;
	private LocalDate dataAtualizacao;

	public PrecificacaoModel() {

	}

	public BigDecimal getIcmsSaida() {
		return icmsSaida;
	}

	public void setIcmsSaida(BigDecimal icmsSaida) {
		this.icmsSaida = icmsSaida;
	}

	public BigDecimal getPis() {
		return pis;
	}

	public void setPis(BigDecimal pis) {
		this.pis = pis;
	}

	public BigDecimal getCofins() {
		return cofins;
	}

	public void setCofins(BigDecimal cofins) {
		this.cofins = cofins;
	}

	public BigDecimal getIss() {
		return iss;
	}

	public void setIss(BigDecimal iss) {
		this.iss = iss;
	}

	public BigDecimal getCsll() {
		return csll;
	}

	public void setCsll(BigDecimal csll) {
		this.csll = csll;
	}

	public BigDecimal getIrpj() {
		return irpj;
	}

	public void setIrpj(BigDecimal irpj) {
		this.irpj = irpj;
	}

	public BigDecimal getComissoes() {
		return comissoes;
	}

	public void setComissoes(BigDecimal comissoes) {
		this.comissoes = comissoes;
	}

	public BigDecimal getDespesasFixas() {
		return despesasFixas;
	}

	public void setDespesasFixas(BigDecimal despesasFixas) {
		this.despesasFixas = despesasFixas;
	}

	public BigDecimal getOutrasDespesas() {
		return outrasDespesas;
	}

	public void setOutrasDespesas(BigDecimal outrasDespesas) {
		this.outrasDespesas = outrasDespesas;
	}

	public BigDecimal getPrecoMinimoVenda() {
		return precoMinimoVenda;
	}

	public void setPrecoMinimoVenda(BigDecimal precoMinimoVenda) {
		this.precoMinimoVenda = precoMinimoVenda;
	}

	public BigDecimal getMargemBruta() {
		return margemBruta;
	}

	public void setMargemBruta(BigDecimal margemBruta) {
		this.margemBruta = margemBruta;
	}

	public BigDecimal getPrecoRefSugerido() {
		return precoRefSugerido;
	}

	public void setPrecoRefSugerido(BigDecimal precoRefSugerido) {
		this.precoRefSugerido = precoRefSugerido;
	}

	public BigDecimal getNovoPreco() {
		return novoPreco;
	}

	public void setNovoPreco(BigDecimal novoPreco) {
		this.novoPreco = novoPreco;
	}

	public BigDecimal getPercentualAtacado() {
		return percentualAtacado;
	}

	public void setPercentualAtacado(BigDecimal percentualAtacado) {
		this.percentualAtacado = percentualAtacado;
	}

	public BigDecimal getPrecoAtacado() {
		return precoAtacado;
	}

	public void setPrecoAtacado(BigDecimal precoAtacado) {
		this.precoAtacado = precoAtacado;
	}

	public LocalDate getDataEfetivacao() {
		return dataEfetivacao;
	}

	public void setDataEfetivacao(LocalDate dataEfetivacao) {
		this.dataEfetivacao = dataEfetivacao;
	}

	public LocalDate getDataAtualizacao() {
		return dataAtualizacao;
	}

	public void setDataAtualizacao(LocalDate dataAtualizacao) {
		this.dataAtualizacao = dataAtualizacao;
	}

	public Integer getLoja() {
		return loja;
	}

	public void setLoja(Integer loja) {
		this.loja = loja;
	}

	public Integer getCodigoProduto() {
		return codigoProduto;
	}

	public void setCodigoProduto(Integer codigoProduto) {
		this.codigoProduto = codigoProduto;
	}

	public BigDecimal getPrecoFabrica() {
		return precoFabrica;
	}

	public void setPrecoFabrica(BigDecimal precoFabrica) {
		this.precoFabrica = precoFabrica;
	}

	public BigDecimal getIpi() {
		return ipi;
	}

	public void setIpi(BigDecimal ipi) {
		this.ipi = ipi;
	}

	public BigDecimal getOutrasNF() {
		return outrasNF;
	}

	public void setOutrasNF(BigDecimal outrasNF) {
		this.outrasNF = outrasNF;
	}

	public BigDecimal getImpostoRetido() {
		return impostoRetido;
	}

	public void setImpostoRetido(BigDecimal impostoRetido) {
		this.impostoRetido = impostoRetido;
	}

	public BigDecimal getCreditoIcms() {
		return creditoIcms;
	}

	public void setCreditoIcms(BigDecimal creditoIcms) {
		this.creditoIcms = creditoIcms;
	}

	public BigDecimal getCreditoPisCofins() {
		return creditoPisCofins;
	}

	public void setCreditoPisCofins(BigDecimal creditoPisCofins) {
		this.creditoPisCofins = creditoPisCofins;
	}

	public BigDecimal getFreteDeduzido() {
		return freteDeduzido;
	}

	public void setFreteDeduzido(BigDecimal freteDeduzido) {
		this.freteDeduzido = freteDeduzido;
	}

	public BigDecimal getCustoContabil() {
		return custoContabil;
	}

	public void setCustoContabil(BigDecimal custoContabil) {
		this.custoContabil = custoContabil;
	}

	public BigDecimal getJurosPrazoFrete() {
		return jurosPrazoFrete;
	}

	public void setJurosPrazoFrete(BigDecimal jurosPrazoFrete) {
		this.jurosPrazoFrete = jurosPrazoFrete;
	}

	public BigDecimal getJurosPrazoMercadoria() {
		return jurosPrazoMercadoria;
	}

	public void setJurosPrazoMercadoria(BigDecimal jurosPrazoMercadoria) {
		this.jurosPrazoMercadoria = jurosPrazoMercadoria;
	}

	public BigDecimal getPerdas() {
		return perdas;
	}

	public void setPerdas(BigDecimal perdas) {
		this.perdas = perdas;
	}

	public BigDecimal getOperacaoLogistica() {
		return operacaoLogistica;
	}

	public void setOperacaoLogistica(BigDecimal operacaoLogistica) {
		this.operacaoLogistica = operacaoLogistica;
	}

	public BigDecimal getDescarreto() {
		return descarreto;
	}

	public void setDescarreto(BigDecimal descarreto) {
		this.descarreto = descarreto;
	}

	public BigDecimal getFunef() {
		return funef;
	}

	public void setFunef(BigDecimal funef) {
		this.funef = funef;
	}

	public BigDecimal getIncentivo() {
		return incentivo;
	}

	public void setIncentivo(BigDecimal incentivo) {
		this.incentivo = incentivo;
	}

	public BigDecimal getCustoCorrigido() {
		return custoCorrigido;
	}

	public void setCustoCorrigido(BigDecimal custoCorrigido) {
		this.custoCorrigido = custoCorrigido;
	}

	public BigDecimal getPrecoCusto() {
		return precoCusto;
	}

	public void setPrecoCusto(BigDecimal precoCusto) {
		this.precoCusto = precoCusto;
	}

	public LocalDate getDataPrecificacao() {
		return dataPrecificacao;
	}

	public void setDataPrecificacao(LocalDate dataPrecificacao) {
		this.dataPrecificacao = dataPrecificacao;
	}
	
	public BigDecimal getPrecoReferencia() {
		return precoReferencia;
	}

	public void setPrecoReferencia(BigDecimal precoReferencia) {
		this.precoReferencia = precoReferencia;
	}

}
