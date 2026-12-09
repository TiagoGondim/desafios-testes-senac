import java.util.Scanner;

public class cenario02 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Usuário: ");
        String usuario = teclado.nextLine();

        System.out.print("Senha: ");
        String senha = teclado.nextLine();

        if (usuario.equals("admin") && senha.equals("123456")) {
            System.out.println("Login realizado!");
        } else {
            System.out.println("Usuário ou senha inválidos");
        }
    }
}


// Esperado: Login realizado!
