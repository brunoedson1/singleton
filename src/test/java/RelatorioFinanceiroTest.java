import br.ufjf.padroesdeprojeto.RelatorioFinanceiro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RelatorioFinanceiroTest {
    @Test
    public void testUnicidadeDaInstancia() {
        RelatorioFinanceiro r1 = RelatorioFinanceiro.getInstancia();
        RelatorioFinanceiro r2 = RelatorioFinanceiro.getInstancia();
        assertSame(r1, r2);
    }

    @Test
    public void testConteudoCompartilhado() {
        RelatorioFinanceiro r1 = RelatorioFinanceiro.getInstancia();
        r1.setConteudo("Novo conteúdo");
        RelatorioFinanceiro r2 = RelatorioFinanceiro.getInstancia();
        assertEquals("Novo conteúdo", r2.getConteudo());
    }
}

