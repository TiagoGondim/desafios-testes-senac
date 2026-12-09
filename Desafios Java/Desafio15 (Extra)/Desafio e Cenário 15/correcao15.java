// Desafio 15 – Sistema de login
// Problema: O sistema utiliza comparação inadequada para verificar o conteúdo de Strings em Java.

public class correcao15 {
    public static void main(String[] args) {

        String usuario = "admin";
        String senha = "123456";

        if (usuario.equals("admin") && senha.equals("123456")) {
            System.out.println("Login realizado!");
        } else {
            System.out.println("Usuário ou senha inválidos");
        }
    }
}

// - Resposta: O código usa == para comparar Strings, e em Java o == compara a referência (se é o mesmo objeto na memória), não o texto.