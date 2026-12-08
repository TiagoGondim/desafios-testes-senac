public class cenario03 {

    public static void main(String[] args) {

        double media = 8.0;

        if (media >= 8) {
            System.out.println("Aprovado");
        } else if (media >= 6) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");

        }
    }
}

// A media sobe para 8 para aprovação e 6 para recuperação, oque pode interferir na quantidade de alunos aprovados e em recuperação.