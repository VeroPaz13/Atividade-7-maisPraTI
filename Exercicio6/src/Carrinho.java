import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Carrinho {
    private final List<ItemCarrinho> itens;
    private final Moeda moeda;

    public Carrinho(List<ItemCarrinho> itens, Moeda moeda) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.moeda = moeda;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public Dinheiro getTotal() {
        BigDecimal soma = itens.stream()
                .map(i -> i.getTotal().getValor())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Dinheiro(soma, moeda);
    }

    public Carrinho adicionarItem(Produto produto, int quantidade) {
        List<ItemCarrinho> novos = new ArrayList<>(itens);
        novos.add(new ItemCarrinho(produto, quantidade));
        return new Carrinho(novos, moeda);
    }

    public Carrinho removerItem(String nomeProduto) {
        List<ItemCarrinho> novos = itens.stream()
                .filter(i -> !i.getProduto().getNome().equalsIgnoreCase(nomeProduto))
                .collect(Collectors.toList());
        return new Carrinho(novos, moeda);
    }

    public Carrinho aplicarCupom(BigDecimal percentual) {
        Dinheiro totalComDesconto = getTotal().aplicarDesconto(percentual);
        Produto desconto = new Produto("Carrinho com desconto", totalComDesconto);
        List<ItemCarrinho> unicoItem = List.of(new ItemCarrinho(desconto, 1));
        return new Carrinho(unicoItem, moeda);
    }
}
