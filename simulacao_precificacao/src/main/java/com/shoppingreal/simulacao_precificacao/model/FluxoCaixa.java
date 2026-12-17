package com.shoppingreal.simulacao_precificacao.model;


import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.shoppingreal.simulacao_precificacao.enums.TipoRecebimento;
import com.shoppingreal.simulacao_precificacao.enums.Loja;
import com.shoppingreal.simulacao_precificacao.enums.Movimentacao;
import com.shoppingreal.simulacao_precificacao.enums.Caixa;

@Entity
@Table(name = "fluxo_caixa")
public class FluxoCaixa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private LocalDate data;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Loja loja;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Caixa caixa;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Movimentacao movimentacao;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private TipoRecebimento tipo;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal valor;
	
	@Column(length = 255)
	private String observacao;

	public FluxoCaixa() {
	}

	public FluxoCaixa(Long id, LocalDate data, Loja loja,
			Caixa caixa, Movimentacao movimentacao, TipoRecebimento tipo,
			BigDecimal valor, String observacao) {
		this.id = id;
		this.data = data;
		this.loja = loja;
		this.caixa = caixa;
		this.movimentacao = movimentacao;
		this.tipo = tipo;
		this.valor = valor;
		this.observacao = observacao;
	}

	public Caixa getCaixa() {
		return caixa;
	}

	public void setCaixa(Caixa caixa) {
		this.caixa = caixa;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public TipoRecebimento getTipo() {
		return tipo;
	}

	public void setTipo(TipoRecebimento tipo) {
		this.tipo = tipo;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public Loja getLoja() {
		return loja;
	}

	public void setLoja(Loja loja) {
		this.loja = loja;
	}

	public Movimentacao getMovimentacao() {
		return movimentacao;
	}

	public void setMovimentacao(Movimentacao movimentacao) {
		this.movimentacao = movimentacao;
	}
	
}
