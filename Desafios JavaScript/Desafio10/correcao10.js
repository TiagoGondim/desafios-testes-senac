// Desafio 10 – Validação de formulário
// Problema: O sistema deve verificar se o usuário preencheu o nome antes de continuar.

function validarNome(nome) {

    if (nome === "") {
        return "Nome obrigatório";
    }

    return "Cadastro realizado!";
}

console.log(validarNome("Pedro"));

// - Pergunta: O programa está comparando o conteúdo da variável ou atribuindo um novo valor?

// - Resposta: Está atribuindo. O if usa = no lugar de === o código joga uma string vazia dentro de nome.