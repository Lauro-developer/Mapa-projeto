package model;

/**
 * Generaliza os atributos comuns a todos os perfis do sistema (Fase 5).
 */
public abstract class Usuario {
    private String nome;
    private String login;
    private String senha;

    protected Usuario(String nome) {
        this.nome = Validacao.texto(nome, "Nome");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = Validacao.texto(nome, "Nome");
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = Validacao.texto(login, "Login");
    }

    // A senha só pode ser definida; não existe getter para não expô-la.
    public void setSenha(String senha) {
        this.senha = Validacao.texto(senha, "Senha");
    }

    /**
     * Comparação segura (sem NullPointerException) usada pelas subclasses
     * ao implementarem Autenticacao.
     */
    protected boolean credenciaisConferem(String login, String senha) {
        return this.login != null
                && this.senha != null
                && this.login.equals(login)
                && this.senha.equals(senha);
    }
}
