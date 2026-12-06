package model;

import java.util.Locale;

/**
 * Avaliação de um aluno em uma turma (Fase 3).
 * A nota é privada e só pode ser alterada por atribuirNota(), que valida o intervalo 0 a 10.
 */
public class Avaliacao {
    private double nota;
    private String descricao;
    private final Turma turma;

    public Avaliacao(String descricao, Turma turma) {
        this.descricao = Validacao.texto(descricao, "Descrição da avaliação");
        if (turma == null) {
            throw new IllegalArgumentException("A avaliação deve estar associada a uma turma.");
        }
        this.turma = turma;
    }

    public void atribuirNota(double valor) {
        // NaN falharia nas duas comparações abaixo, por isso é checado à parte.
        if (Double.isNaN(valor) || valor < 0 || valor > 10) {
            throw new IllegalArgumentException("Nota inválida. Informe uma nota entre 0 e 10.");
        }
        this.nota = valor;
    }

    public double getNota() {
        return nota;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = Validacao.texto(descricao, "Descrição da avaliação");
    }

    public Turma getTurma() {
        return turma;
    }

    /** Formata uma nota com uma casa decimal (ex.: 7,5). */
    public static String formatarNota(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%.1f", valor);
    }
}
