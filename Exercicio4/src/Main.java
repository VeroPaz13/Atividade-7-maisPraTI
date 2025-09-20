//Exercício 4 — Polimorfismo com Interface (IMeioTransporte)
//Defina a interface IMeioTransporte com acelerar() e frear(). Implemente Carro,
//Bicicleta e Trem, cada um com lógica própria de variação de velocidade e limites.
//No método principal, crie uma lista de IMeioTransporte, percorra e invoque
//acelerar()/frear() demonstrando polimorfismo. Trate operações inválidas com
//exceções apropriadas.

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IMeioTransporte> meios = new ArrayList<>();
        meios.add(new Carro());
        meios.add(new Bicicleta());
        meios.add(new Trem());

        for (IMeioTransporte meio : meios) {
            try {
                System.out.println("== " + meio.getNome() + " ==");

                meio.acelerar(50);
                System.out.println("Velocidade após acelerar: " + meio.getVelocidade() + " km/h");

                meio.frear(20);
                System.out.println("Velocidade após frear: " + meio.getVelocidade() + " km/h");

                // Teste forçando erro
                meio.frear(1000);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

            System.out.println();
        }
    }
}