///Desafio 02 – Verificação de aprovação
///Problema: O sistema deve informar se o aluno foi aprovado, ficou em recuperação ou foi reprovado.

public class correcao02 {
    public static void main(String[] args) {

        double media = 6.5;

        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media <= 5) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Recuperação");
        }
    }
}

/// - Pergunta: As mensagens estão sendo exibidas corretamente para cada faixa de nota?

// - Resposta: O código apresenta um erro de sinal (< ou >), no lugar de maior que no else if deve ser menor que.