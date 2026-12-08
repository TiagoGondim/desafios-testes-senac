
function calcularFrete(valorCompra) {
    let frete = 20;
    if (valorCompra > 200) {
        frete = 0;
    } else {
        frete = 20;
    }
    return valorCompra + frete;
}

console.log(calcularFrete(300));

// - Resposta: Compra abaixo de 200 (paga frete)
 