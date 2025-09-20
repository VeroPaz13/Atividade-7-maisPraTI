//Exercício 7 — Generics (Repositório Genérico em Memória)
//Defina Identificavel com getId(). Crie IRepository<T extends Identificavel, ID>
//com salvar, buscarPorId (retorna Optional<T>), listarTodos e remover.
//Implemente InMemoryRepository com Map<ID, T>, garanta que listarTodos
//devolva cópia imutável e lance EntidadeNaoEncontradaException ao remover ID
//inexistente. Use com entidades como Produto e Funcionario.

public class Main {
    public static void main(String[] args) {
        // Repositório de produtos
        IRepository<Produto, Integer> repoProdutos = new InMemoryRepository<>();
        repoProdutos.salvar(new Produto(1, "Notebook"));
        repoProdutos.salvar(new Produto(2, "Teclado"));
        repoProdutos.salvar(new Produto(3, "Mouse"));

        System.out.println("Produtos cadastrados:");
        repoProdutos.listarTodos().forEach(System.out::println);

        System.out.println("\nBuscar produto ID 2:");
        repoProdutos.buscarPorId(2).ifPresent(System.out::println);

        repoProdutos.remover(3);
        System.out.println("\nApós remover ID 3:");
        repoProdutos.listarTodos().forEach(System.out::println);

        // Repositório de funcionários
        IRepository<Funcionario, String> repoFuncionarios = new InMemoryRepository<>();
        repoFuncionarios.salvar(new Funcionario("f001", "Ana"));
        repoFuncionarios.salvar(new Funcionario("f002", "Carlos"));

        System.out.println("\nFuncionários cadastrados:");
        repoFuncionarios.listarTodos().forEach(System.out::println);

        try {
            repoFuncionarios.remover("f999");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("\nErro: " + e.getMessage());
        }
    }
}
