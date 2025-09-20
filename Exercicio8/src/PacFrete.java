import java.math.BigDecimal;

public class PacFrete implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {

        return new BigDecimal("15.00");
    }
}
