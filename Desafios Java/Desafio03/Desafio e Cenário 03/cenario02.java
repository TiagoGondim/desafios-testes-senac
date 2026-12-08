import java.util.Scanner;

public class cenario02 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

       System.out.print("Qual valor da compra: ");
        double valorCompra = scan.nextDouble();

        double desconto = 10;

        double valorFinal = valorCompra - (valorCompra * desconto / 100);

        System.out.println("Valor final: R$ " + valorFinal);

    }
}

// Cria um sistema que armazena o valor digitado e calcula o valor, porém o desconto é 0.