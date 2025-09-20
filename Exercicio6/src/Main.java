//Exercício 6 — Imutabilidade e Objetos de Valor (Carrinho de Compras)
//Crie o objeto de valor imutável Dinheiro (valor BigDecimal e enum Moeda) com
//equals/hashCode coerentes. Modele Produto, ItemCarrinho e um Carrinho cuja
//lista de itens seja imutável: operações de adicionar/remover/aplicar cupom retornam
//um novo carrinho. Valide quantidades > 0, proíba valores negativos e limite cupons
//a 30% com arredondamento bancário. Demonstre o fluxo completo em testes.
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", new Dinheiro(new BigDecimal("3500.00"), Moeda.BRL));
        Produto p2 = new Produto("Mouse", new Dinheiro(new BigDecimal("150.00"), Moeda.BRL));
        Produto p3 = new Produto("Teclado", new Dinheiro(new BigDecimal("300.00"), Moeda.BRL));

        Carrinho carrinho = new Carrinho(java.util.Collections.emptyList(), Moeda.BRL);

        carrinho = carrinho.adicionarItem(p1, 1);
        carrinho = carrinho.adicionarItem(p2, 2);
        carrinho = carrinho.adicionarItem(p3, 1);

        System.out.println("Carrinho inicial:");
        carrinho.getItens().forEach(i ->
                System.out.println(i.getProduto().getNome() + " x" + i.getQuantidade() + " = " + i.getTotal()));
        System.out.println("Total: " + carrinho.getTotal());

        carrinho = carrinho.removerItem("Mouse");
        System.out.println("\nCarrinho após remover Mouse:");
        carrinho.getItens().forEach(i ->
                System.out.println(i.getProduto().getNome() + " x" + i.getQuantidade() + " = " + i.getTotal()));
        System.out.println("Total: " + carrinho.getTotal());

        carrinho = carrinho.aplicarCupom(new BigDecimal("0.20"));
        System.out.println("\nCarrinho após aplicar 20% de desconto:");
        carrinho.getItens().forEach(i ->
                System.out.println(i.getProduto().getNome() + " = " + i.getTotal()));
        System.out.println("Total com desconto: " + carrinho.getTotal());
    }
}
