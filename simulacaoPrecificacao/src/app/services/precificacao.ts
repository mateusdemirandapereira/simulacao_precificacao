import { Injectable, inject } from '@angular/core';
import { HttpClient } from "@angular/common/http";
import { Observable } from "rxjs";

import { Precificacao as  PrecificacaoModel } from "../models/precificacao";

@Injectable({
  providedIn: 'root',
})
export class Precificacao {

  private http = inject(HttpClient);

  private readonly apiUrl = "/api/precificacoes";

  salvar(precificacao: PrecificacaoModel): Observable<string> {

      return this.http.post(this.apiUrl, precificacao, {responseType: "text"});

  }


  buscarProdutoParaPrecificacao(loja:number, codigo: number): Observable<PrecificacaoModel[]> {

    return this.http.get<PrecificacaoModel[]>(`/api/produtos/buscar-precificacao`, {

      params: {
        loja, codigo
      }
    });
  }


}
