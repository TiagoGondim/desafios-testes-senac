const carrinho = [
    { produto: "Cabo A", preco: 10 },
    { produto: "Cabo B", preco: 10 },
    { produto: "Cabo C", preco: 10 }
];

function calcularTotal(carrinho) {
    let total = 0;
    for (let item of carrinho) {
        total += item.preco;
    }
    return total;
}

console.log("Total da compra:", calcularTotal(carrinho));

// Esperado: Total da compra: 30