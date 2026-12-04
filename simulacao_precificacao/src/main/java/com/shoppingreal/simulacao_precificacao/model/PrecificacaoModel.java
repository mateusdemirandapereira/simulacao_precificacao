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
	
	public PrecificacaoModel() {
		
		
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

}







