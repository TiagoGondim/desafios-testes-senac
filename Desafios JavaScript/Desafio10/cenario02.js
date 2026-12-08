function validarNome(nome) {
    if (nome === "") {
        return "Nome obrigatório";
    }
    return "Cadastro realizado!";
}

const nomes = ["Pedro", "", "Ana"];

for (const nome of nomes) {
    console.log(validarNome(nome));
}

// - Resposta: Cadastro realizado! / Nome obrigatório / Cadastro realizado!