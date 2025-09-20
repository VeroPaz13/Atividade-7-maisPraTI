//Exercício 5 — Abstração (Sistema de Pagamentos)
//Implemente a classe abstrata FormaPagamento com validarPagamento() e
//processarPagamento(BigDecimal valor). Crie CartaoCredito, Boleto e Pix com
//validações específicas (ex.: número do cartão, formato de boleto, chave Pix). Simule
//o uso de cada forma por polimorfismo e trate erros de validação com exceções
//específicas (ex.: PagamentoInvalidoException).
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaPagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new CartaoCredito("1234567890123456")); // válido
        pagamentos.add(new Boleto("12345678901234567890123456789012345678901234567")); // válido
        pagamentos.add(new Pix("carla@gmail.com")); // válido
        pagamentos.add(new Pix("chave-invalida")); // inválido

        for (FormaPagamento pagamento : pagamentos) {
            try {
                pagamento.processarPagamento(new BigDecimal("250.75"));
            } catch (PagamentoInvalidoException e) {
                System.out.println("Erro ao processar pagamento: " + e.getMessage());
            }
        }
    }
}
