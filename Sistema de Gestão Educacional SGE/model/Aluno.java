package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalDouble;

public class Aluno extends Usuario implements Autenticacao, Relatorio {
    private final int matricula;
    private String curso;
    // Inicializada na declaração: vale para qualquer construtor.
    private final ArrayList<Avaliacao> avaliacoes = new ArrayList<>();

    public Aluno(String nome, int matricula, String curso) {
        super(nome);
        this.matricula = Validacao.positivo(matricula, "Matrícula");
        this.curso = Validacao.texto(curso, "Curso");
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = Validacao.texto(curso, "Curso");
    }

    // A matrícula identifica o aluno: só tem getter.
    public int getMatricula() {
        return matricula;
    }

    /** Visão somente leitura: as avaliações só entram por adicionarAvaliacao(). */
    public List<Avaliacao> getAvaliacoes() {
        return Collections.unmodifiableList(avaliacoes);
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        if (avaliacao == null) {
            throw new IllegalArgumentException("Avaliação não pode ser nula.");
        }
        avaliacoes.add(avaliacao);
    }

    public OptionalDouble calcularMedia() {
        return avaliacoes.stream().mapToDouble(Avaliacao::getNota).average();
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return credenciaisConferem(login, senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Nome: " + getNome());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);

        if (avaliacoes.isEmpty()) {
            System.out.println("Avaliações: nenhuma registrada.");
            return;
        }

        System.out.println("Avaliações:");
        for (Avaliacao a : avaliacoes) {
            System.out.println("  - " + a.getDescricao()
                    + " (turma " + a.getTurma().getCodigo() + "): "
                    + Avaliacao.formatarNota(a.getNota()));
        }
        calcularMedia().ifPresent(m -> System.out.println("Média: " + Avaliacao.formatarNota(m)));
    }
}
