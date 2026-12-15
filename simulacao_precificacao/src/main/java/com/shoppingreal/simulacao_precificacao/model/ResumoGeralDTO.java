package com.shoppingreal.simulacao_precificacao.model;

import java.math.BigDecimal;

public class ResumoGeralDTO {
	
	private BigDecimal totalEntradas;
	private BigDecimal totalRetiradas;
	private BigDecimal saldoGeral;
	
	public ResumoGeralDTO() {}
	
	public ResumoGeralDTO(BigDecimal totalEntrada, BigDecimal totalRetiradas, 
			BigDecimal saldoGeral) {
		
		this.totalEntradas = totalEntrada;
		this.totalRetiradas = totalRetiradas;
		this.saldoGeral = saldoGeral;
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

	public BigDecimal getSaldoGeral() {
		return saldoGeral;
	}

	public void setSaldoGeral(BigDecimal saldoGeral) {
		this.saldoGeral = saldoGeral;
	}
	
	
	

}
