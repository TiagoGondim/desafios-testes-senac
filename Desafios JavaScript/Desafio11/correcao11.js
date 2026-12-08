//Desafio 11 – Cálculo de frete
//Problema: Uma loja oferece frete grátis para compras acima de R$ 200. Nas demais compras, o frete custa R$ 20.
function calcularFrete(valorCompra) {

    let frete = 20;

    if (valorCompra > 200) {
        frete = 20;
    } else {
        frete = 0;
    }

    return valorCompra + frete;
}

console.log(calcularFrete(250));


// - Pergunta: A condição e os valores do frete estão corretos?

// - Resposta: A condição está certa, mas os valores estão invertidos. 