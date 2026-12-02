package src.model;

abstract class Usuario {
    private String login;
    private String Senha;

    public void setLogin(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public void setSenha(String senha) {
        Senha = senha;
    }

    public String getSenha() {
        return Senha;
    }
}
