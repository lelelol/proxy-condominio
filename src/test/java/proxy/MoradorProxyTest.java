package proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MoradorProxyTest {

    @BeforeEach
    void setUp() {
        BD.addMorador(new Morador(101, "João", "Bloco A", 850.0f, 900.0f));
        BD.addMorador(new Morador(102, "Maria", "Bloco A", 1000.0f, 1000.0f));
    }

    @Test
    void deveRetornarDadosPessoaisMorador() {
        MoradorProxy morador = new MoradorProxy(101);

        assertEquals(Arrays.asList("João", "Bloco A"), morador.obterDadosPessoais());
    }

    @Test
    void deveRetonarPagamentosMorador() {
        Funcionario funcionario = new Funcionario("Ana", true);
        MoradorProxy morador = new MoradorProxy(102);

        assertEquals(Arrays.asList(1000.0f, 1000.0f), morador.obterPagamentos(funcionario));
    }

    @Test
    void deveRetonarExcecaoUsuarioNaoAutorizadoConsultarPagamentosMorador() {
        try {
            Funcionario funcionario = new Funcionario("Joana", false);
            MoradorProxy morador = new MoradorProxy(102);

            morador.obterPagamentos(funcionario);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Funcionário não autorizado", e.getMessage());
        }
    }
}
