// Desafio 12 – Busca de usuário
// Problema: O sistema deve encontrar um usuário pelo nome.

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

console.log(buscarUsuario("Lucas"));

// - Pergunta: Por que a busca pode apresentar erro dependendo do nome pesquisado?
// - Resposta: Porque o for usa <= no lugar de <. A lista tem 3 usuários.