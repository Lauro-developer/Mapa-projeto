package src.model;

import java.util.ArrayList;

public class Aluno extends Usuario implements Autenticacao {
    private String nome;
    private int matricula;
    private String curso;
    private ArrayList<Avaliacao> avaliacoes;

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public Aluno() {
        avaliacoes = new ArrayList<Avaliacao>();
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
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
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
    }
}
