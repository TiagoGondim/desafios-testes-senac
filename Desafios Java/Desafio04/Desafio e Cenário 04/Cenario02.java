import java.util.ArrayList;

public class Cenario02 {
    public static void main(String[] args) {

        ArrayList<String> alunos = new ArrayList<>();

        alunos.add("Ana");

        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(alunos.get(i));
        }
    }
}

// - Saída: imprime só "Ana", sem erro.