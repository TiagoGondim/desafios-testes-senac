public class cenario03 {
    public static void main(String[] args) {

        String usuario = "ADMIN".toLowerCase();
        String senha = "123456";

        if (usuario.equals("admin") && senha.equals("123456")) {
            System.out.println("Login realizado!");
        } else {
            System.out.println("Usuário ou senha inválidos");
        }
    }
}

// Esperado: Login realizado!
