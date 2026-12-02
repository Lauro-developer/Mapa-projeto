package src.model;

public class CursoPresencial extends Curso {
    private String SalaDeAula;

    public String getSalaDeAula() {
        return SalaDeAula;
    }

    public void setSalaDeAula(String salaDeAula) {
        SalaDeAula = salaDeAula;
    }

    @Override
    public void detalharCurso() {
        System.out.println("Numero da sala de aula: " + SalaDeAula);
    }
}
