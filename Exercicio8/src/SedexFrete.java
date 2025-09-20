import java.math.BigDecimal;
import java.math.RoundingMode;

public class SedexFrete implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        BigDecimal valor = new BigDecimal("20.00")
                .add(pedido.getValorTotal().multiply(new BigDecimal("0.05")));
        // Limitar a 2 casas decimais
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}

