import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export type TipoRecebimento = | "DINHEIRO" | "SLIPS" | "NOTINHAS";

export type LojaFluxoCaixa = | "SHOPPING_REAL" | "REAL_MAXX";

export type MovimentacaoFluxoCaixa = | "ENTRADA" | "RETIRADA";

export type CaixaFluxoCaixa = | "CAIXA_01" | "CAIXA_02" | "CAIXA_REAL_MAXX" | "CAIXA_CRED";

export interface LancamentoFluxoCaixaRequest {
  data: string;
  loja: LojaFluxoCaixa;
  caixa: CaixaFluxoCaixa;
  movimentacao: MovimentacaoFluxoCaixa;
  tipo: TipoRecebimento;
  valor: number;
  observacao?: string;
}

export interface LancamentoFluxoCaixa {
  id: number;
  data: string;
  loja: LojaFluxoCaixa;
  caixa: CaixaFluxoCaixa;
  movimentacao: MovimentacaoFluxoCaixa;
  tipo: TipoRecebimento
  valor: number;
  observacao?: string;
}


export interface ResumoGeral {

  totalEntradas: number;
  totalRetiradas: number;
  saldoGeral: number;
}


export interface ResumoLoja {

  loja: LojaFluxoCaixa;
  totalEntradas: number;
  totalRetiradas: number;
  saldo: number;
}

@Injectable({
  providedIn: 'root',
})
export class FluxoCaixa {

   private http = inject(HttpClient);

  private readonly API_URL = '/api/fluxo-caixa';

  salvar(lancamento: LancamentoFluxoCaixaRequest): Observable<LancamentoFluxoCaixa> {
    return this.http.post<LancamentoFluxoCaixa>(
      this.API_URL,
      lancamento
    );
  }

  listarTodos(): Observable<LancamentoFluxoCaixa[]> {

      return this.http.get<LancamentoFluxoCaixa[]>(this.API_URL);
  }

  
  obterResumoGeral(): Observable<ResumoGeral> {

    return this.http.get<ResumoGeral>(`${this.API_URL}/resumo-geral`);
  }

  atualizar(id: number, lancamento: LancamentoFluxoCaixaRequest): Observable<LancamentoFluxoCaixa> {
    return this.http.put<LancamentoFluxoCaixa>(
      `${this.API_URL}/${id}`,
      lancamento
    );
  }

  deletar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.API_URL}/${id}`);
  }

  obterResumoPorLojas(): Observable<ResumoLoja[]> {

    return this.http.get<ResumoLoja[]>(`${this.API_URL}/resumo-lojas`);
  }


  obterResumoPorLojasDiario(): Observable<ResumoLoja[]> {

    return this.http.get<ResumoLoja[]>(`${this.API_URL}/resumo-lojas-diario`);
  }







}
