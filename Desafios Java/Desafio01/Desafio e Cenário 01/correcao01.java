/// - Desafio 01 – Cálculo de média
/// - Problema: O programa deveria calcular a média de três notas, mas apresenta um resultado incorreto.

public class correcao01 {
    public static void main(String[] args) {

        double nota1 = 8.0;
        double nota2 = 7.0;
        double nota3 = 9.0;

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("Média: " + media);
    }
}

/// - Pergunta: Por que a média apresentada não é 8?

// - Resposta: O código apreseSnta erro na linha 10, o erro é devido ao () parentêses que não estão na formula de calculo de média. Daí o programa está dividindo e somando, porém ele precisa resolver a formíla entre parentese e depois dividir o resultado por 3.






