package model;

public interface Autenticacao {

    /**
     * @return true se login e senha conferem com as credenciais do usuário.
     */
    boolean autenticar(String login, String senha);
}
