import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export type TipoRecebimento = | "DINHEIRO" | "SLIPS" | "NOTINHAS";

export type LojaFluxoCaixa = | "SHOPPING_REAL" | "REAL_MAXX";

export type MovimentacaoFluxoCaixa = | "ENTRADA" | "RETIRADA";

export interface LancamentoFluxoCaixaRequest {
  data: string;
  loja: LojaFluxoCaixa;
  movimentacao: MovimentacaoFluxoCaixa;
  tipo: TipoRecebimento;
  valor: number;
}

export interface LancamentoFluxoCaixa {
  id: number;
  data: string;
  loja: LojaFluxoCaixa;
  movimentacao: MovimentacaoFluxoCaixa;
  tipo: TipoRecebimento
  valor: number;
}


export interface ResumoGeral {

  totalEntradas: number;
  totalRetiradas: number;
  saldoGeral: number;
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


}
