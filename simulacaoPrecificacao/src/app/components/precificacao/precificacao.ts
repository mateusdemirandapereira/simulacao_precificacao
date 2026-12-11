import { Component, inject } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';

import { Precificacao as PrecificacaoService } from "../../services/precificacao"
import { Precificacao as PrecificacaoModel } from "../../models/precificacao";

@Component({
  selector: 'app-precificacao',
  imports: [
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    FormsModule,
    MatIconModule
  ],
  templateUrl: './precificacao.html',
  styleUrl: './precificacao.css',
})
export class Precificacao {

  loja: number = 0;
  codigoProduto: number = 0;

  precoFabrica: number = 0.00;
  precoFabricaOriginal: number = 0.00;
  custoContabil: number = 0.00;
  custoContabilOriginal: number = 0.00;
  custoCorrigido: number = 0.00;
  precoCusto: number = 0.00;


  ipi: number = 0.00;
  outrasNF: number = 0.00;
  impostoRetido: number = 0.00;
  creditoIcms: number = 0.00;
  creditoPisCofins: number = 0.00;
  freteDeduzido: number = 0.00;
  jurosPrazoFrete: number = 0;
  jurosPrazoMercadoria: number = 0.00;

  perdas: number = 0.00;
  operacaoLogistica: number = 0.00;

  descarreto: number = 0.00;
  funef: number = 0.00;
  incentivo: number = 0.00;

  dataPrecificacao: string = this.obterDataAtual();


  icmsSaida: number = 0.00;
  pis: number = 0.00;
  cofins: number = 0.00;
  iss: number = 0.00;
  csll: number = 0.00;
  irpj: number = 0.00;
  comissoes: number = 0.00;
  despesasFixas: number = 0.00;
  outrasDespesas: number = 0.00;
  precoMinimoVenda: number = 0.00;
  margemBruta: number = 0.00;
  precoRefSugerido: number = 0.00;
  precoReferencia: number = 0.00;
  novoPreco: number = 0.00;
  percentualAtacado: number = 0.00;
  precoAtacado: number = 0.00;
  dataEfetivacao: string = this.obterDataAtual();
  dataAtualizacao: string = this.obterDataAtual();

  private precificacaoService = inject(PrecificacaoService);

  private get baseCalculoImposto(): number {

    return this.precoFabricaOriginal !== null ? this.precoFabricaOriginal : (Number(this.precoFabrica) || 0);
  }

  salvar(): void {

    if (this.loja <= 0) {

      alert("Informe um loja valida.");
      return;
    }

    if (this.codigoProduto <= 0) {

      alert("Informe um codigo de produto valido.");
      return;
    }


    const precificacao: PrecificacaoModel = {

      loja: this.loja,
      codigoProduto: this.codigoProduto,

      precoFabrica: this.precoFabrica,
      ipi: this.ipi,
      outrasNF: this.outrasNF,
      impostoRetido: this.impostoRetido,
      creditoIcms: this.creditoIcms,
      creditoPisCofins: this.creditoPisCofins,
      freteDeduzido: this.freteDeduzido,


      custoContabil: this.custoContabil,
      jurosPrazoFrete: this.jurosPrazoFrete,
      jurosPrazoMercadoria: this.jurosPrazoMercadoria,
      perdas: this.perdas,
      operacaoLogistica: this.operacaoLogistica,
      descarreto: this.descarreto,
      funef: this.funef,
      incentivo: this.incentivo,

      custoCorrigido: this.custoCorrigido,
      precoCusto: this.precoCusto,

      dataPrecificacao: this.dataPrecificacao,

      icmsSaida: this.icmsSaida,
      pis: this.pis,
      cofins: this.cofins,
      iss: this.iss,
      csll: this.csll,
      irpj:this.irpj,
      comissoes: this.comissoes,
      despesasFixas: this.despesasFixas,
      outrasDespesas: this.outrasDespesas,
      precoMinimoVenda: this.precoMinimoVenda,
      margemBruta: this.margemBruta,
      precoRefSugerido: this.precoRefSugerido,
      precoReferencia: this.precoReferencia,
      novoPreco: this.novoPreco,
      percentualAtacado: this.percentualAtacado,
      precoAtacado: this.precoAtacado,
      dataEfetivacao: this.dataEfetivacao,
      dataAtualizacao: this.dataAtualizacao
    };


    this.precificacaoService.salvar(precificacao).subscribe({

      next: (resposta) => {

        alert(resposta || "Precificação salva com sucesso!");
      },

      error: (erro) => {

        console.error("Erro ao salvar precificação: ", erro);

        const mensagem = typeof erro.error === "string" ? erro.error : "Não foi possivel salvar a precificação.";

        alert(mensagem);
      }
    })
  }


  buscarProdutoParaPrecificacao(): void {


    if (this.loja <= 0) {

      alert("Informe um loja valida.");
      return;
    }


    if (this.codigoProduto <= 0) {

      alert("Informe um codigo de prdouto valido.");
      return;
    }


    this.precificacaoService.buscarProdutoParaPrecificacao(this.loja, this.codigoProduto).subscribe({
      next: (resposta) => {

        if (!resposta || resposta.length === 0) {

          alert("Produto não localizado Informe os dados manualmente.");

          this.limparDadosProduto();

          return;
        }


        const produto = resposta[0];

        this.loja = produto.loja;
        this.codigoProduto = produto.codigoProduto;

        this.precoFabrica = produto.precoFabrica;
        this.precoFabricaOriginal = produto.precoFabrica;
        this.ipi = produto.ipi;
        this.outrasNF = this.outrasNF;
        this.impostoRetido = produto.impostoRetido;
        this.creditoIcms = produto.creditoIcms;
        this.creditoPisCofins = produto.creditoPisCofins;
        this.freteDeduzido = produto.freteDeduzido;
        this.custoContabil = produto.custoContabil;
        this.custoContabilOriginal = produto.custoContabil;
        this.jurosPrazoFrete = produto.jurosPrazoFrete;
        this.jurosPrazoMercadoria = produto.jurosPrazoMercadoria;
        this.perdas = produto.perdas;
        this.operacaoLogistica = produto.operacaoLogistica;
        this.descarreto = produto.descarreto;
        this.funef = 0.00;
        this.incentivo = 0.00;

        this.custoCorrigido = produto.custoCorrigido;
        this.precoCusto = produto.precoCusto;
        this.dataPrecificacao = produto.dataPrecificacao;

        this.icmsSaida = produto.icmsSaida;
        this.pis = produto.pis;
        this.cofins = produto.cofins;
        this.iss = produto.iss;
        this.csll = produto.csll;
        this.irpj = produto.irpj;
        this.comissoes = produto.comissoes;
        this.despesasFixas = produto.despesasFixas
        this.outrasDespesas = produto.outrasDespesas;
        this.precoMinimoVenda = produto.precoMinimoVenda;
        this.margemBruta = produto.margemBruta;
        this.precoRefSugerido = produto.precoRefSugerido;
        this.precoReferencia = produto.precoReferencia;
        this.novoPreco = produto.novoPreco;
        this.percentualAtacado = produto.percentualAtacado;
        this.precoAtacado = produto.precoAtacado;
        this.dataEfetivacao = produto.dataEfetivacao;
        this.dataAtualizacao = produto.dataAtualizacao;


        alert("Produto localizado! dados carregados com sucesso.");
      },

      error: (erro) => {

        console.error("Erro ao buscar produto:", erro);

        console.error("Erro ao buscar produto:", erro);

        console.error("Status HTTP:", erro.status);

        console.error("Mensagem do backend:", erro.error);

        alert(
          `Erro ao consultar produto. Status HTTP: ${erro.status}`
        );


        alert("Não foi possivel consultar o produto no banco de dados do Nerus.");
      }
    })



  }

  private limparDadosProduto(): void {

    this.precoFabrica = 0;
    this.precoFabricaOriginal = 0;
    this.custoContabil = 0;
    this.custoContabilOriginal = 0;
    this.custoCorrigido = 0;
    this.precoCusto = 0;
    this.ipi = 0;
    this.outrasNF = 0;
    this.impostoRetido = 0;
    this.creditoIcms = 0;
    this.creditoPisCofins = 0;
    this.freteDeduzido = 0;

    this.jurosPrazoFrete = 0;
    this.jurosPrazoMercadoria = 0;

    this.perdas = 0;
    this.operacaoLogistica = 0;
    this.descarreto = 0;

    this.funef = 0;
    this.incentivo = 0;

    this.dataPrecificacao = this.obterDataAtual();

  }

  obterDataAtual(): string {

    const hoje = new Date();

    const ano = hoje.getFullYear();
    const mes = String(hoje.getMonth() + 1).padStart(2, "0");
    const dia = String(hoje.getDate()).padStart(2, "0");


    return `${ano}-${mes}-${dia}`;
  }



  ipiR(): number {

    return this.baseCalculoImposto / 100 * this.ipi;
  }

  outrasNFR(): number {
    return this.baseCalculoImposto / 100 * this.outrasNF;
  }

  impostoRetidoR(): number {
    return this.baseCalculoImposto / 100 * this.impostoRetido;
  }

  creditoIcmsR(): number {
    return this.baseCalculoImposto / 100 * this.creditoIcms;
  }

  creditoPisCofinsR(): number {
    return this.baseCalculoImposto / 100 * this.creditoPisCofins;
  }

  freteDeduzidoR(): number {
    return this.baseCalculoImposto / 100 * this.freteDeduzido;
  }

  calcularCustoContabil(): void {
    this.custoContabil = this.precoFabrica + this.ipiR() + this.outrasNFR() +
      this.impostoRetidoR() + this.creditoIcmsR() + this.creditoPisCofinsR() + this.freteDeduzidoR();

      this.calcularCustoContabilOriginal();
      this.calcularCustoCorrigido();

  }

  calcularCustoContabilOriginal(): void {
    this.custoContabilOriginal = this.precoFabricaOriginal + this.ipiR() + this.outrasNFR() +
      this.impostoRetidoR() + this.creditoIcmsR() + this.creditoPisCofinsR() + this.freteDeduzidoR();

    this.calcularCustoCorrigido();
  }




  jurosPrazoFreteR(): number {
    return this.freteDeduzidoR() / 100 * this.jurosPrazoFrete;
  }


  jurosPrazoMercadoriaR(): number {

    return (this.custoContabilOriginal + this.creditoIcmsR()) / 100 * this.jurosPrazoMercadoria;
  }


  perdasR() {

    return this.custoContabilOriginal / 100 * this.perdas;
  }

  operacaoLogisticaR() {

    return this.custoContabilOriginal / 100 * this.operacaoLogistica;
  }


  descarretoR(): number {

    return this.custoContabilOriginal / 100 * this.descarreto;
  }


  funefR(): number {

    return this.custoContabilOriginal / 100 * this.funef;
  }


  incentivoR(): number {

    return this.custoContabilOriginal / 100 * this.incentivo;
  }

  calcularCusto(): number {
    return this.custoContabil + this.jurosPrazoFreteR() + this.jurosPrazoMercadoriaR() + this.perdasR()
      + this.operacaoLogisticaR() + this.descarretoR() + this.funefR() + this.incentivoR();
  }

  calcularCustoCorrigido(): void {

    this.custoCorrigido = this.calcularCusto();

    this.calcularPrecoCusto();
  }


  calcularPrecoCusto(): void {

    this.precoCusto = this.calcularCusto();

  }

}
