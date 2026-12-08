function validarNome(nome) {
    if (nome === "") {
        return "Nome obrigatório";
    }
    return "Cadastro realizado!";
}

console.log(validarNome(""));

// - Resposta: Nome obrigatório