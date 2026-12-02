package src.model;

public class CursoEAD extends Curso {
    private String plataformaVirtual;

    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }

    public void setPlataformaVirtual(String plataformaVirtual) {
        this.plataformaVirtual = plataformaVirtual;
    }

    @Override
    public void detalharCurso() {
        System.out.println("Sua plataforma virtual é o: " + plataformaVirtual);
    }
}
