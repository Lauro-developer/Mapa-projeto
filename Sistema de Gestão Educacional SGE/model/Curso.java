package model;

public class Curso implements Relatorio {
    private String nome;
    private final int codigo;
    private int cargaHoraria;

    public Curso(String nome, int codigo, int cargaHoraria) {
        this.nome = Validacao.texto(nome, "Nome do curso");
        this.codigo = Validacao.positivo(codigo, "Código do curso");
        this.cargaHoraria = Validacao.positivo(cargaHoraria, "Carga horária");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = Validacao.texto(nome, "Nome do curso");
    }

    // O código identifica o curso: só tem getter.
    public int getCodigo() {
        return codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = Validacao.positivo(cargaHoraria, "Carga horária");
    }

    /** Tipo do curso; as subclasses sobrescrevem. */
    public String getTipo() {
        return "Geral";
    }

    /** Informações do curso; as subclasses sobrescrevem para detalhar o seu formato (Fase 4). */
    public void detalharCurso() {
        System.out.println("Curso: " + nome + " | Carga horária: " + cargaHoraria + "h");
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Nome: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Carga horária: " + cargaHoraria + "h");
        System.out.println("Tipo: " + getTipo());
    }
}
