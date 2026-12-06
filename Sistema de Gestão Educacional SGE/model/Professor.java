package model;

public class Professor extends Usuario implements Autenticacao, Relatorio {
    private String especialidade;
    private final int registro;

    public Professor(String nome, String especialidade, int registro) {
        super(nome);
        this.especialidade = Validacao.texto(especialidade, "Especialidade");
        this.registro = Validacao.positivo(registro, "Registro");
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = Validacao.texto(especialidade, "Especialidade");
    }

    // O registro identifica o professor: só tem getter.
    public int getRegistro() {
        return registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return credenciaisConferem(login, senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Nome: " + getNome());
        System.out.println("Registro: " + registro);
        System.out.println("Especialidade: " + especialidade);
    }
}
