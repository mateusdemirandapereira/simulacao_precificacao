import { Routes } from '@angular/router';
import { Produto } from "./components/produto/produto";
import { Precificacao } from "./components/precificacao/precificacao";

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
		path: "",
		redirectTo: "simulacao",
		pathMatch: "full"
	}
	
];
