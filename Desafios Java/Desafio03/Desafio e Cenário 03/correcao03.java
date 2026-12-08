///Desafio 03 – Desconto em uma compra
///Problema: Uma loja oferece 10% de desconto em compras acima de R$ 100.

public class correcao03 {
    public static void main(String[] args) {

        double valorCompra = 150.00;
        double desconto = 10;

        double valorFinal = valorCompra - (valorCompra * desconto / 100);

        System.out.println("Valor final: R$ " + valorFinal);
    }
}

// Pergunta: O desconto está sendo calculado como 10% do valor da compra?

/// Resposta: A formula de calculo estava errada, devido a um erro de formula.

