// Desafio 09 – Conversão de temperatura
// Problema: O sistema deve converter uma temperatura em Celsius para Fahrenheit.

function converterTemperatura(celsius) {
    return celsius * 9 / 5 + 32;
}

console.log(converterTemperatura(30));

// - Pergunta: A fórmula matemática está sendo aplicada corretamente?

// - Resposta: A fórmula está fora de ordem: o código faz celsius + 32 * 9 / 5, e como a multiplicação e a divisão acontecem antes da soma, o 32 é multiplicado por 9/5 em vez do celsius