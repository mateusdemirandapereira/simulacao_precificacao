export interface Precificacao {

    loja: number;
    codigoProduto: number;

    precoFabrica: number;
    ipi: number;
    outrasNF: number;
    impostoRetido: number;
    creditoIcms: number;
    creditoPisCofins: number;
    freteDeduzido: number;

    custoContabil: number;
    jurosPrazoFrete: number;
    jurosPrazoMercadoria: number;
    perdas: number;
    operacaoLogistica: number;
    descarreto: number;
    funef: number;
    incentivo: number;

    custoCorrigido: number;
    precoCusto: number;
    dataPrecificacao: string;

    icmsSaida: number;
    pis: number;
    cofins: number;
    iss: number;
    csll: number;
    irpj: number;
    comissoes: number;
    despesasFixas: number;
    outrasDespesas: number;
    precoMinimoVenda: number;
    margemBruta: number;
    precoRefSugerido: number;
    precoReferencia: number;
    novoPreco: number;
    percentualAtacado: number;
    precoAtacado: number;
    dataEfetivacao: string;
    dataAtualizacao: string;

}
