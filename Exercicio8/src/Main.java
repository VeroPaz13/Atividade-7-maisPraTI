//Exercício 8 — Padrão Strategy (Cálculo de Frete com Lambdas)
//Modele CalculadoraFrete com calcular(Pedido): BigDecimal. Crie estratégias
//Sedex, Pac e RetiradaNaLoja e permita injeção/troca da estratégia no Pedido.
//Acrescente uma estratégia promocional via lambda (frete grátis acima de X). Valide
//CEP/região e dispare exceções para CEP inválido. Mostre a troca de estratégia em
//tempo de execução.
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        try {
            // Pedido com SEDEX
            Pedido pedido = new Pedido("12345678", new BigDecimal("350.00"), new SedexFrete());
            System.out.println("Frete (Sedex): R$ " + pedido.calcularFrete());

            // Trocar PAC
            pedido.setCalculadoraFrete(new PacFrete());
            System.out.println("Frete (PAC): R$ " + pedido.calcularFrete());

            // Trocar para retirada na loja
            pedido.setCalculadoraFrete(new RetiradaNaLoja());
            System.out.println("Frete (Retirada na Loja): R$ " + pedido.calcularFrete());

            // Aplicar estratégia promocional com lambda
            CalculadoraFrete fretePromocional = p ->
                    p.getValorTotal().compareTo(new BigDecimal("200")) >= 0
                            ? BigDecimal.ZERO
                            : new BigDecimal("25.00");

            pedido.setCalculadoraFrete(fretePromocional);
            System.out.println("Frete (Promoção): R$ " + pedido.calcularFrete());

            // Exemplo de CEP inválido
            Pedido pedidoInvalido = new Pedido("12AB567", new BigDecimal("100.00"), new SedexFrete());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
