public class cenario01 {
    public static void main(String[] args) {

        double nota1 = 5.0;
        double nota2 = 5.0;
        double nota3 = 5.0;

        double media = (nota1 + nota2 + nota3) / 3;

        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media < 5) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Recuperação");
        }
    }
}

// - Cria um sistema de calculo de média e depois indica se o status de acordo com a média.