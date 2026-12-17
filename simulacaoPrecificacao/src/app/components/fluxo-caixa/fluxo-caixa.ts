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
  ResumoGeral,
  ResumoLoja,
  CaixaFluxoCaixa, 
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
    "caixa",
    'movimentacao',
    'tipo',
    'valor',
    "observacao",
    'acoes'
  ];

  lancamentos = new MatTableDataSource<Lancamento>([]);

  @ViewChild(MatSort) sort!: MatSort;

  totalEntradasGeral = 0;
  totalRetiradasGeral = 0;
  saldoGeral = 0;

  totalEntradasShoppingReal = 0;
  totalRetiradasShoppingReal = 0;
  saldoShoppingReal = 0;

  totalEntradasRealMaxx = 0;
  totalRetiradasRealMaxx = 0;
  saldoRealMaxx = 0;

  totalEntradasShoppingRealDia = 0;
  totalRetiradasShoppingRealDia = 0;
  saldoShoppingRealDia = 0;

  totalEntradasRealMaxxDia = 0;
  totalRetiradasRealMaxxDia = 0;
  saldoRealMaxxDia = 0;

  // ==========================================
  // FORMULÁRIO
  // ==========================================

  lancamento: {
    data: string;
    loja: LojaFluxoCaixa | '';
    caixa: CaixaFluxoCaixa | "";
    movimentacao: MovimentacaoFluxoCaixa | '';
    tipo: TipoRecebimento | '';
    valor: number | null;
    observacao: string;
  } = {
    data: '',
    loja: '',
    caixa: "",
    movimentacao: '',
    tipo: '',
    valor: null,
    observacao: ""
  };

  private idEdicao: number | null = null;

  // ==========================================
  // INICIALIZAÇÃO
  // ==========================================

  ngOnInit(): void {
    this.limparFormulario();
    this.carregarLancamentos();
    this.carregarResumoGeral();
    this.carregarResumoPorLojas();
    this.carregarResumoPorLojasDiario();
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

  carregarResumoPorLojasDiario(): void {
    this.fluxoCaixaService.obterResumoPorLojasDiario().subscribe({
      next: (resumos: ResumoLoja[]) => {
        this.totalEntradasShoppingRealDia = 0;
        this.totalRetiradasShoppingRealDia = 0;
        this.saldoShoppingRealDia = 0;

        this.totalEntradasRealMaxxDia = 0;
        this.totalRetiradasRealMaxxDia = 0;
        this.saldoRealMaxxDia = 0;

        for (const item of resumos) {
          if (item.loja === 'SHOPPING_REAL') {
            this.totalEntradasShoppingRealDia = item.totalEntradas;
            this.totalRetiradasShoppingRealDia = item.totalRetiradas;
            this.saldoShoppingRealDia = item.saldo;
          } else if (item.loja === 'REAL_MAXX') {
            this.totalEntradasRealMaxxDia = item.totalEntradas;
            this.totalRetiradasRealMaxxDia = item.totalRetiradas;
            this.saldoRealMaxxDia = item.saldo;
          }
        }
      },
      error: (erro) => {
        console.error('Erro ao carregar resumo diário por lojas:', erro);
      }
    });
  }


  carregarResumoPorLojas(): void {

    this.fluxoCaixaService.obterResumoPorLojas().subscribe({
      next: (resumos: ResumoLoja[]) => {
          this.totalEntradasShoppingReal = 0;
          this.totalRetiradasShoppingReal = 0;
          this.saldoShoppingReal = 0;

          this.totalEntradasRealMaxx = 0;
          this.totalRetiradasRealMaxx = 0;
          this.saldoRealMaxx = 0;

          for (const item of resumos) {

              if (item.loja == "SHOPPING_REAL") {

                  this.totalEntradasShoppingReal = item.totalEntradas;
                  this.totalRetiradasShoppingReal = item.totalRetiradas;
                  this.saldoShoppingReal = item.saldo;
              } else if (item.loja == "REAL_MAXX") {
                  this.totalEntradasRealMaxx = item.totalEntradas;
                  this.totalRetiradasRealMaxx = item.totalRetiradas;
                  this.saldoRealMaxx = item.saldo;

              }
          }

      },
      error: (erro) => {

        console.log("Erro ao carregar resumo por lojas: ", erro);
      }
    })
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

    if (!this.lancamento.caixa) {
      alert("Selecione o caixa.");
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
      caixa: this.lancamento.caixa,
      movimentacao: this.lancamento.movimentacao,
      tipo: this.lancamento.tipo,
      valor,
      observacao: this.lancamento.observacao?.trim() || undefined
    };

    // ==========================================
    // CADASTRO
    // ==========================================

    if (this.idEdicao === null) {

      this.fluxoCaixaService.salvar(dados).subscribe({

        next: (resposta) => {

          this.carregarLancamentos();
          this.carregarResumoGeral();
          this.carregarResumoPorLojas();
          this.carregarResumoPorLojasDiario();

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

        // ==========================================
    // EDIÇÃO
    // ==========================================

    this.fluxoCaixaService.atualizar(this.idEdicao, dados).subscribe({

      next: () => {
        this.carregarLancamentos();
        this.carregarResumoGeral();
        this.carregarResumoPorLojas();
        this.carregarResumoPorLojasDiario();

        alert('Lançamento atualizado com sucesso!');

        this.limparFormulario();
      },

      error: (erro) => {
        console.error('Erro ao atualizar lançamento:', erro);
        alert('Não foi possível atualizar o lançamento.');
      }

    });


  
  }

  // ==========================================
  // EDITAR
  // ==========================================

  editar(item: Lancamento): void {

    this.idEdicao = item.id;

    this.lancamento = {
      data: item.data,
      loja: item.loja,
      caixa: item.caixa || "",
      movimentacao: item.movimentacao,
      tipo: item.tipo,
      valor: Math.abs(item.valor),
      observacao: item.observacao || ""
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

    this.fluxoCaixaService.deletar(id).subscribe({

      next: () => {
        this.carregarLancamentos();
        this.carregarResumoGeral();
        this.carregarResumoPorLojas();
        this.carregarResumoPorLojasDiario();

        if (this.idEdicao === id) {
          this.limparFormulario();
        }

        alert('Lançamento excluído com sucesso!');
      },

      error: (erro) => {
        console.error('Erro ao excluir lançamento:', erro);
        alert('Não foi possível excluir o lançamento.');
      }

    });

  }


  // ==========================================
  // LIMPAR FORMULÁRIO
  // ==========================================

  limparFormulario(): void {

    this.idEdicao = null;

    this.lancamento = {
      data: '',
      loja: '',
      caixa: "",
      movimentacao: '',
      tipo: '',
      valor: null,
      observacao: ""
    };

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




}