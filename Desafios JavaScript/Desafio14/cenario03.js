// Cenario03 – produto mais caro no começo e mais barato no final
const carrinho = [
    { produto: "Monitor", preco: 800 },
    { produto: "Mouse", preco: 50 }
];

function calcularTotal(carrinho) {
    let total = 0;
    for (let item of carrinho) {
        total += item.preco;
    }
    return total;
}

console.log("Total da compra:", calcularTotal(carrinho));

// Esperado: Total da compra: 850