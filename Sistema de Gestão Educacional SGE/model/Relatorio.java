package model;

/**
 * Contrato do relatório polimórfico (Fase 6): cada entidade decide
 * quais informações exibir ao gerar o seu relatório.
 */
public interface Relatorio {

    void gerarRelatorio();
}
