import java.util.Scanner;

public class cenario02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = scan.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scan.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = scan.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.print("\nMedia:" + media);

        if (media >= 7) {
            System.out.println("\nAprovado");
        } else if (media < 5) {
            System.out.println("\nReprovado");
        } else {
            System.out.println("\nRecuperação");
        }
    }
}

// Cria sistema de armazenamento de respostas, depois calcula a média e responde de acordo com a média.