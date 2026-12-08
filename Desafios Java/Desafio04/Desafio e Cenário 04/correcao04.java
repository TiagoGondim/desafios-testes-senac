/// Desafio 04 – Percorrendo uma lista
/// Problema: O sistema deve exibir todos os nomes cadastrados.
import java.util.ArrayList;

public class correcao04 {
    public static void main(String[] args) {

        ArrayList<String> alunos = new ArrayList<>();

        alunos.add("Ana");
        alunos.add("Pedro");
        alunos.add("Lucas");
        alunos.add("Maria");

        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(alunos.get(i));
        }
    }
}

// Pergunta: Por que o programa apresenta um erro durante a execução?

// - O for usa <= no lugar de <. A lista tem 4 nomes, mas a contagem das posições começa no 0, então ela vai de 0 até 3.