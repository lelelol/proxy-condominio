package proxy;

import java.util.List;

public class MoradorProxy implements IMorador {

    private Morador morador;

    private Integer apartamento;

    public MoradorProxy(Integer apartamento) {
        this.apartamento = apartamento;
    }

    @Override
    public List<String> obterDadosPessoais() {
        if (this.morador == null) {
            this.morador = new Morador(this.apartamento);
        }
        return this.morador.obterDadosPessoais();
    }

    @Override
    public List<Float> obterPagamentos(Funcionario funcionario) {
        if (!funcionario.isAdministrador()) {
            throw new IllegalArgumentException("Funcionário não autorizado");
        }
        if (this.morador == null) {
            this.morador = new Morador(this.apartamento);
        }
        return this.morador.obterPagamentos(funcionario);
    }
}
