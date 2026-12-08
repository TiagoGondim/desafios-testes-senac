import java.util.ArrayList;

public class Cenario01 {
    public static void main(String[] args) {

        ArrayList<String> alunos = new ArrayList<>();

        alunos.add("Tiago");
        alunos.add("Yan");
        alunos.add("Caio");
        alunos.add("Daniel");

        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(alunos.get(i));
        }
    }
}

//- Alterar os nomes não altera a funcionalidade do código.