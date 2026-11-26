package proxy;

import java.util.List;

public interface IMorador {
    List<String> obterDadosPessoais();
    List<Float> obterPagamentos(Funcionario funcionario);
}
