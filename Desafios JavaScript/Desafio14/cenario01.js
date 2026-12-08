const carrinho = [
    { produto: "Caneta", preco: 5 },
    { produto: "Caderno", preco: 15 }
];

function calcularTotal(carrinho) {
    let total = 0;
    for (let item of carrinho) {
        total += item.preco;
    }
    return total;
}

console.log("Total da compra:", calcularTotal(carrinho));

// Esperado: Total da compra: 20