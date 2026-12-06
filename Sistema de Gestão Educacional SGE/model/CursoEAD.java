package model;

public class CursoEAD extends Curso {
    private String plataformaVirtual;

    public CursoEAD(String nome, int codigo, int cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        this.plataformaVirtual = Validacao.texto(plataformaVirtual, "Plataforma virtual");
    }

    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }

    public void setPlataformaVirtual(String plataformaVirtual) {
        this.plataformaVirtual = Validacao.texto(plataformaVirtual, "Plataforma virtual");
    }

    @Override
    public String getTipo() {
        return "EAD";
    }

    @Override
    public void detalharCurso() {
        System.out.println("Curso EAD: " + getNome()
                + " | Carga horária: " + getCargaHoraria() + "h"
                + " | Plataforma virtual: " + plataformaVirtual);
    }

    @Override
    public void gerarRelatorio() {
        super.gerarRelatorio();
        System.out.println("Plataforma virtual: " + plataformaVirtual);
    }
}
