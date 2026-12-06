package model;

/**
 * Validações básicas reutilizadas pelas entidades do pacote model.
 * Todas lançam IllegalArgumentException com uma mensagem pronta para o usuário.
 */
final class Validacao {

    private Validacao() {
    }

    static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Campo obrigatório não preenchido: " + campo + ".");
        }
        return valor.trim();
    }

    static int positivo(int valor, String campo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O campo " + campo + " deve ser um número maior que zero.");
        }
        return valor;
    }
}
