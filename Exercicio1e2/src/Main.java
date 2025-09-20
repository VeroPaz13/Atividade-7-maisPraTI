// Exercício 1 — Encapsulamento (Classe Produto) 
// Implemente a classe Produto com atributos privados nome, preco e 
// quantidadeEmEstoque. Forneça getters e setters com validações: preco e 
// quantidadeEmEstoque não podem ser negativos e nome não pode ser nulo ou 
// vazio. Lance IllegalArgumentException em casos inválidos. Demonstre o uso 
// criando instâncias, alterando valores válidos e tentando atribuições inválidas. 

// Exercício 2 — Encapsulamento com Validação de Regra (Desconto) 
// Estenda Produto com o método aplicarDesconto(double porcentagem). Permita 
// apenas valores entre 0 e 50 (inclusive) e lance exceção (IllegalArgumentException 
// ou DescontoInvalidoException) se a regra for violada. Mostre, em um main ou 
// testes, o preço antes/depois do desconto e a reação a entradas inválidas. 
// import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Televisão", new BigDecimal("5500.00"), 10);

        System.out.println("Preço original:");
        p1.exibirInfo();

        System.out.println("\nAtualizando com valor válido");

        p1.setPreco(new BigDecimal("4200.00"));
        p1.exibirInfo();
        System.out.println("---------------------------------");
        System.out.println("\nAtualizando com valor inválido");

        try {
            p1.setPreco(new BigDecimal("-100.00")); //preço negativo
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("---------------------------------");
        System.out.println("\nAtualizando com nome vazio e nulo");

        try {
            p1.setNome(""); // valor inválido (vazio)
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            p1.setNome(null); // valor inválido (nulo)
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("---------------------------------------------------");
        System.out.println("\nAtualizando com quantidade inválida de estoque.");

        try {
            p1.setQuantidadeEmEstoque(-5); //estoque negativo
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("---------------------------------");
        System.out.println("Testando descontos.");
        p1.aplicarDesconto(10); //desconto válido
        System.out.println("\nApós aplicar 10% de desconto:");
        p1.exibirInfo();

        System.out.println("\nTestando desconto inválido acima do permitido.");
        try {
            p1.aplicarDesconto(60); // inválido (>50)
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao aplicar desconto: " + e.getMessage());
        }

        System.out.println("\nTestando desconto inválido abaixo do permitido.");
        try {
            p1.aplicarDesconto(-5); // inválido (<0)
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao aplicar desconto: " + e.getMessage());
        }
    }
}
