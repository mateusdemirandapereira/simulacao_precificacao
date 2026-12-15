import { Routes } from '@angular/router';
import { Produto } from "./components/produto/produto";
import { Precificacao } from "./components/precificacao/precificacao";
import { FluxoCaixa } from "./components/fluxo-caixa/fluxo-caixa";

export const routes: Routes = [
	
	{
		path: "simulacao",
		component: Produto
	},

	{
		path: 'precificacao',
		component: Precificacao
	},
	{
 		 path: 'fluxo-caixa',
 		 component: FluxoCaixa
	},
	
	{
		path: "",
		redirectTo: "simulacao",
		pathMatch: "full"
	}
	
];
