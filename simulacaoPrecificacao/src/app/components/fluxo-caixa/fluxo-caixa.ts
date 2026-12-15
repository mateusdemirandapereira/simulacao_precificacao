import {
  Component,
  OnInit,
  AfterViewInit,
  ViewChild,
  inject
} from '@angular/core';

import {
  FluxoCaixa as FluxoCaixaService,
  LancamentoFluxoCaixa,
  LancamentoFluxoCaixaRequest,
  LojaFluxoCaixa,
  MovimentacaoFluxoCaixa,
  TipoRecebimento,
  ResumoGeral 
} from '../../services/fluxo-caixa/fluxo-caixa';

import { CommonModule, CurrencyPipe, DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatTooltipModule } from '@angular/material/tooltip';

interface Lancamento extends LancamentoFluxoCaixa {}

interface ResumoDiario {
  data: string;
  loja: LojaFluxoCaixa;
  entradas: number;
  retiradas: number;
  saldo: number;
}

@Component({
  selector: 'app-fluxo-caixa',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    CurrencyPipe,
    DatePipe,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatIconModule,
    MatTableModule,
    MatSortModule,
    MatTooltipModule
  ],
  templateUrl: './fluxo-caixa.html',
  styleUrl: './fluxo-caixa.css'
})

export class FluxoCaixa implements OnInit, AfterViewInit {

  private fluxoCaixaService = inject(FluxoCaixaService);

  // ==========================================
  // CONFIGURAÇÕES DA TABELA
  // ==========================================

  colunas: string[] = [
    'data',
    'loja',
    'movimentacao',
    'tipo',
    'valor',
    'acoes'
  ];

  lancamentos = new MatTableDataSource<Lancamento>([]);

  @ViewChild(MatSort) sort!: MatSort;

  totalEntradasGeral = 0;
  totalRetiradasGeral = 0;
  saldoGeral = 0;

  // ==========================================
  // FORMULÁRIO
  // ==========================================

  lancamento: {
    data: string;
    loja: LojaFluxoCaixa | '';
    movimentacao: MovimentacaoFluxoCaixa | '';
    tipo: TipoRecebimento | '';
    valor: number | null;
  } = {
    data: '',
    loja: '',
    movimentacao: '',
    tipo: '',
    valor: null
  };

  private idEdicao: number | null = null;

  // ==========================================
  // INICIALIZAÇÃO
  // ==========================================

  ngOnInit(): void {
    this.limparFormulario();
    this.carregarLancamentos();
    this.carregarResumoGeral();
  }

  ngAfterViewInit(): void {
    this.lancamentos.sort = this.sort;
  }


  carregarLancamentos(): void {
    this.fluxoCaixaService.listarTodos().subscribe({

      next: (dados) => {
          this.lancamentos.data = dados;
      },

      error: (erro) => {

          console.error("Erro ao carregar lançamento: ", erro);
          alert("Não foi possivel carregar o historico de laçamentos.");
      }
    });
  }


  carregarResumoGeral(): void {
    this.fluxoCaixaService.obterResumoGeral().subscribe({

        next: (resumo: ResumoGeral) => {

            this.totalEntradasGeral = resumo.totalEntradas;
            this.totalRetiradasGeral = resumo.totalRetiradas;
            this.saldoGeral = resumo.saldoGeral;
        },

        error: (erro) => {
          console.error("Erro ao carregar resumo geral: ", erro);
        }
    });

  }

  // ==========================================
  // SALVAR LANÇAMENTO
  // ==========================================

  salvar(): void {

    if (!this.lancamento.data) {
      alert('Informe a data do lançamento.');
      return;
    }

    if (!this.lancamento.loja) {
      alert('Selecione a loja.');
      return;
    }

    if (!this.lancamento.movimentacao) {
      alert('Selecione a movimentação.');
      return;
    }

    if (!this.lancamento.tipo) {
      alert('Selecione o tipo de recebimento.');
      return;
    }

    if (
      this.lancamento.valor === null ||
      !Number.isFinite(this.lancamento.valor) ||
      this.lancamento.valor <= 0
    ) {
      alert('Informe um valor válido.');
      return;
    }

    const valor = this.lancamento.movimentacao === 'RETIRADA'
      ? -Math.abs(this.lancamento.valor)
      : Math.abs(this.lancamento.valor);

    const dados: LancamentoFluxoCaixaRequest = {
      data: this.lancamento.data,
      loja: this.lancamento.loja,
      movimentacao: this.lancamento.movimentacao,
      tipo: this.lancamento.tipo,
      valor
    };

    // ==========================================
    // CADASTRO
    // ==========================================

    if (this.idEdicao === null) {

      this.fluxoCaixaService.salvar(dados).subscribe({

        next: (resposta) => {

          this.carregarLancamentos();
          this.carregarResumoGeral();

          alert('Lançamento registrado com sucesso!');

          this.limparFormulario();

        },

        error: (erro) => {

          console.error('Erro ao salvar lançamento:', erro);

          alert('Não foi possível registrar o lançamento.');

        }

      });

      return;
    }

  
  }

  // ==========================================
  // EDITAR
  // ==========================================

  editar(item: Lancamento): void {

    this.idEdicao = item.id;

    this.lancamento = {
      data: item.data,
      loja: item.loja,
      movimentacao: item.movimentacao,
      tipo: item.tipo,
      valor: Math.abs(item.valor)
    };

    window.scrollTo({
      top: 0,
      behavior: 'smooth'
    });

  }

  // ==========================================
  // EXCLUIR
  // ==========================================

  excluir(id: number): void {

    const confirmar = confirm(
      'Deseja realmente excluir este lançamento?'
    );

    if (!confirmar) {
      return;
    }

    alert('A exclusão será integrada ao backend na próxima etapa.');

  }

  // ==========================================
  // LIMPAR FORMULÁRIO
  // ==========================================

  limparFormulario(): void {

    this.idEdicao = null;

    this.lancamento = {
      data: '',
      loja: '',
      movimentacao: '',
      tipo: '',
      valor: null
    };

  }


  // ==========================================
  // RESUMO SHOPPING REAL
  // ==========================================

  get totalEntradasShoppingReal(): number {
    return this.calcularEntradas('SHOPPING_REAL');
  }

  get totalRetiradasShoppingReal(): number {
    return this.calcularRetiradas('SHOPPING_REAL');
  }

  get saldoShoppingReal(): number {
    return this.totalEntradasShoppingReal - this.totalRetiradasShoppingReal;
  }

  // ==========================================
  // RESUMO REAL MAXX
  // ==========================================

  get totalEntradasRealMaxx(): number {
    return this.calcularEntradas('REAL_MAXX');
  }

  get totalRetiradasRealMaxx(): number {
    return this.calcularRetiradas('REAL_MAXX');
  }

  get saldoRealMaxx(): number {
    return this.totalEntradasRealMaxx - this.totalRetiradasRealMaxx;
  }

  // ==========================================
  // SOMATÓRIO DIÁRIO
  // ==========================================

  get resumosDiarios(): ResumoDiario[] {

    const agrupamento = new Map<string, ResumoDiario>();

    for (const item of this.lancamentos.data) {

      const chave = `${item.data}_${item.loja}`;

      if (!agrupamento.has(chave)) {

        agrupamento.set(chave, {
          data: item.data,
          loja: item.loja,
          entradas: 0,
          retiradas: 0,
          saldo: 0
        });

      }

      const resumo = agrupamento.get(chave)!;

      if (item.movimentacao === 'ENTRADA') {
        resumo.entradas += Math.abs(item.valor);
      } else {
        resumo.retiradas += Math.abs(item.valor);
      }

      resumo.saldo += item.valor;

    }

    return Array.from(agrupamento.values())
      .sort((a, b) => b.data.localeCompare(a.data));

  }

  // ==========================================
  // CÁLCULO DE ENTRADAS
  // ==========================================

  private calcularEntradas(loja?: LojaFluxoCaixa): number {

    return this.lancamentos.data

      .filter(item =>
        item.movimentacao === 'ENTRADA' &&
        (!loja || item.loja === loja)
      )

      .reduce(
        (total, item) => total + Math.abs(item.valor),
        0
      );

  }

  // ==========================================
  // CÁLCULO DE RETIRADAS
  // ==========================================

  private calcularRetiradas(loja?: LojaFluxoCaixa): number {

    return this.lancamentos.data

      .filter(item =>
        item.movimentacao === 'RETIRADA' &&
        (!loja || item.loja === loja)
      )

      .reduce(
        (total, item) => total + Math.abs(item.valor),
        0
      );

  }

}