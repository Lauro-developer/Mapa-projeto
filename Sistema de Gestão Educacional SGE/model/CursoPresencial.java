package model;

public class CursoPresencial extends Curso {
    private String salaDeAula;

    public CursoPresencial(String nome, int codigo, int cargaHoraria, String salaDeAula) {
        super(nome, codigo, cargaHoraria);
        this.salaDeAula = Validacao.texto(salaDeAula, "Sala de aula");
    }

    public String getSalaDeAula() {
        return salaDeAula;
    }

    public void setSalaDeAula(String salaDeAula) {
        this.salaDeAula = Validacao.texto(salaDeAula, "Sala de aula");
    }

    @Override
    public String getTipo() {
        return "Presencial";
    }

    @Override
    public void detalharCurso() {
        System.out.println("Curso presencial: " + getNome()
                + " | Carga horária: " + getCargaHoraria() + "h"
                + " | Sala de aula: " + salaDeAula);
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio();
        System.out.println("Sala de aula: " + salaDeAula);
    }
}
