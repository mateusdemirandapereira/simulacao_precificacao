package com.shoppingreal.simulacao_precificacao.model;

import java.math.BigDecimal;

import com.shoppingreal.simulacao_precificacao.enums.Loja;

public class ResumoLojaDTO {
	
	private  Loja loja;
	private BigDecimal totalEntradas;
	private BigDecimal totalRetiradas;
	private BigDecimal saldo;
	
	public ResumoLojaDTO(Loja loja, BigDecimal entradas, BigDecimal retiradas, BigDecimal saldo) {
		
		this.loja = loja;
		this.totalEntradas = entradas;
		this.totalRetiradas = retiradas;
		this.saldo = saldo;
		
	}
	public Loja getLoja() {
		return loja;
	}
	public void setLoja(Loja loja) {
		this.loja = loja;
	}
	public BigDecimal getTotalEntradas() {
		return totalEntradas;
	}
	public void setTotalEntradas(BigDecimal totalEntradas) {
		this.totalEntradas = totalEntradas;
	}
	public BigDecimal getTotalRetiradas() {
		return totalRetiradas;
	}
	public void setTotalRetiradas(BigDecimal totalRetiradas) {
		this.totalRetiradas = totalRetiradas;
	}
	public BigDecimal getSaldo() {
		return saldo;
	}
	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

}
