package br.ufjf.padroesdeprojeto;

public class RelatorioFinanceiro {
    private static RelatorioFinanceiro instancia;
    private String conteudo;

    private RelatorioFinanceiro() {
        this.conteudo = "Relatório financeiro inicializado.";
    }

    public static RelatorioFinanceiro getInstancia() {
        if (instancia == null) {
            instancia = new RelatorioFinanceiro();
        }
        return instancia;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
}
