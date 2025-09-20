import java.math.BigDecimal;

public class Pedido {
    private final String cepDestino;
    private final BigDecimal valorTotal;
    private CalculadoraFrete calculadoraFrete;

    public Pedido(String cepDestino, BigDecimal valorTotal, CalculadoraFrete calculadoraFrete) {
        validarCep(cepDestino);
        this.cepDestino = cepDestino;
        this.valorTotal = valorTotal;
        this.calculadoraFrete = calculadoraFrete;
    }

    private void validarCep(String cep) {
        if (cep == null || !cep.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido: " + cep);
        }
    }

    public BigDecimal calcularFrete() {
        return calculadoraFrete.calcular(this);
    }

    public void setCalculadoraFrete(CalculadoraFrete calculadoraFrete) {
        this.calculadoraFrete = calculadoraFrete;
    }

    public String getCepDestino() {
        return cepDestino;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }
}
