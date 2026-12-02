package src.model;

public class Professor extends Usuario implements Autenticacao {
    private String nome;
    private String especialidade;
    private int registro;

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getRegistro() {
        return registro;
    }

    public void setRegistro(int registro) {
        this.registro = registro;
    }

    @Override
    public void autenticar(String login, String senha) {
        if (login.equals(getLogin()) && senha.equals(getSenha())) {
            System.out.println("Bem vindo ao Sistema:" + nome);
        } else {
            System.out.println("Erro ao tentar logar, senha ou login incorreto");
        }
    }

    public void gerarRelatorio() {
        System.out.println("Nome: " + nome);
        System.out.println("Registro: " + registro);
        System.out.println("Especialidade: " + especialidade);
    }
}
