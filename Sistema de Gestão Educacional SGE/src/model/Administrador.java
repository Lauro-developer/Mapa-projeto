package src.model;

public class Administrador extends Usuario implements Autenticacao {

    @Override
    public void autenticar(String login, String senha) {
        if (login.equals(getLogin()) && senha.equals(getSenha())) {
            System.out.println("Bem vindo ao Sistema: Admistrador");
        } else {
            System.out.println("Erro ao tentar logar, senha ou login incorreto");
        }
    }

}
