// Desafio 14 – Carrinho de compras
// Problema: O sistema deveria somar o preço de todos os produtos do carrinho.

const carrinho = [
    { produto: "Mouse", preco: 50 },
    { produto: "Teclado", preco: 100 },
    { produto: "Monitor", preco: 800 }
];

function calcularTotal(carrinho) {

    let total = 0;

    for (let item of carrinho) {
        total += item.preco;
    }

    return total;
}

console.log("Total da compra:", calcularTotal(carrinho));

// - Pergunta: (se o professor tiver uma pergunta nesse desafio, cola aqui)

// - Resposta: A linha total = item.preco troca o valor do total a cada volta do for, em vez de acumular