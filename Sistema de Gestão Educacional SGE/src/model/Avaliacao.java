package src.model;

public class Avaliacao {
    private int nota;
    private String descricao;

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNota() {
        return nota;
    }

    public void atribuirNota(int valor) {
        if (valor >= 0 && valor <= 10) {
            this.nota = valor;
        } else {
            System.out.println("Valor da nota invalido, tente novamente");
        }
    }
}
