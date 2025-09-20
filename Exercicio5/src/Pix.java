import java.math.BigDecimal;

public class Pix extends FormaPagamento {
    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        if (chavePix == null || chavePix.isBlank()) {
            throw new PagamentoInvalidoException("Chave Pix inválida.");
        }

        boolean email = chavePix.contains("@");
        boolean telefone = chavePix.matches("\\d{11}");
        boolean chaveAleatoria = chavePix.length() == 32;

        if (!(email || telefone || chaveAleatoria)) {
            throw new PagamentoInvalidoException("Formato da chave Pix inválido.");
        }
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        System.out.println("Pagamento de R$" + valor.setScale(2) + " processado via Pix para chave: " + chavePix);
    }
}

