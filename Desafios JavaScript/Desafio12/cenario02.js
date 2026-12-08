const usuarios = [
    { id: 1, nome: "Ana" },
    { id: 2, nome: "Pedro" },
    { id: 3, nome: "Lucas" }
];

function buscarUsuario(nome) {
    for (let i = 0; i < usuarios.length; i++) {
        if (usuarios[i].nome === nome) {
            return usuarios[i];
        }
    }
    return "Usuário não encontrado";
}

console.log(buscarUsuario("pedro"));

// - Resposta: Usuário não encontrado (o === diferencia maiúscula de minúscula)