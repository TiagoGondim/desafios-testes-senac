public class cenario01 {
    public static void main(String[] args) {

        double valorCompra = 150.00;
        double desconto = 15;

        double valorFinal = valorCompra - (valorCompra * desconto / 100);

        System.out.println("Valor final: R$ " + valorFinal);

    }
}
// Resposta: O desconto é aumentado para 15% de desconto.
