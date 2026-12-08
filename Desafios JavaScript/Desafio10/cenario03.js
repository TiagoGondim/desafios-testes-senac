function validarNome(nome) {
    if (nome === "") {
        return "Nome obrigatório";
    }
    return "Cadastro realizado!";
}

const campoNome = "";

console.log(validarNome(campoNome));

// Resposta: O campo do formulário que o usuário não preencheu