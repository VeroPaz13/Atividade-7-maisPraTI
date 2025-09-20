//Exercício 3 — Herança (Hierarquia de Funcionários)
//Crie a classe base Funcionario com protected String nome e protected
//BigDecimal salario (com getters). Crie Gerente e Desenvolvedor que
//sobrescrevem calcularBonus(): 20% do salário para gerente e 10% para
//desenvolvedor. Garanta que salários sejam positivos. Em um programa, coloque
//diferentes funcionários em uma coleção do tipo List<Funcionario> e exiba o bônus
//de cada um.

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Maria Eduarda da Silva", new BigDecimal("10000.00")));
        funcionarios.add(new Desenvolvedor("Carlos Almeida", new BigDecimal("8000.00")));
        funcionarios.add(new Desenvolvedor("Mariana Godoy", new BigDecimal("7000.00")));

        for (Funcionario f : funcionarios) {
            System.out.println(
                    f.getNome() + " - Salário: R$ " + f.getSalario() +
                            " - Bônus: R$ " + f.calcularBonus()
            );
        }
    }
}