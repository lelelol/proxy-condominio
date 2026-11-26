package proxy;

import java.util.Arrays;
import java.util.List;

public class Morador implements IMorador {

    private Integer apartamento;
    private String nome;
    private String bloco;
    private Float pagamento1;
    private Float pagamento2;

    public Morador(int apartamento) {
        this.apartamento = apartamento;
        Morador objeto = BD.getMorador(apartamento);
        this.nome = objeto.nome;
        this.bloco = objeto.bloco;
        this.pagamento1 = objeto.pagamento1;
        this.pagamento2 = objeto.pagamento2;
    }

    public Morador(Integer apartamento, String nome, String bloco, Float pagamento1, Float pagamento2) {
        this.apartamento = apartamento;
        this.nome = nome;
        this.bloco = bloco;
        this.pagamento1 = pagamento1;
        this.pagamento2 = pagamento2;
    }

    public Integer getApartamento() {
        return apartamento;
    }

    @Override
    public List<String> obterDadosPessoais() {
        return Arrays.asList(this.nome, this.bloco);
    }

    @Override
    public List<Float> obterPagamentos(Funcionario funcionario) {
        return Arrays.asList(this.pagamento1, this.pagamento2);
    }
}
