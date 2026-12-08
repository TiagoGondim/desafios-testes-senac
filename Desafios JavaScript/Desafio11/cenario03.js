
function calcularFrete(valorCompra) {
    let frete = 20;
    if (valorCompra > 200) {
        frete = 0;
    } else {
        frete = 20;
    }
    return valorCompra + frete;
}

console.log(calcularFrete(200));

//compra abaixo de extamente 200 (paga frete) Esperado: 220
