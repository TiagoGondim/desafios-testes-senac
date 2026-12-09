public class cenario01 {
    public static void main(String[] args) {

        String usuario = new String("admin");
        String senha = new String("123456");

        if (usuario.equals("admin") && senha.equals("123456")) {
            System.out.println("Login realizado!");
        } else {
            System.out.println("Usuário ou senha inválidos");
        }
    }
}

// Esperado: Login realizado!