public class Trem implements IMeioTransporte {
    private int velocidade = 0;
    private final int VELOCIDADE_MAX = 300;

    @Override
    public void acelerar(int incremento) throws Exception {
        if (velocidade + incremento > VELOCIDADE_MAX) {
            throw new Exception("Trem não pode ultrapassar " + VELOCIDADE_MAX + " km/h");
        }
        velocidade += incremento;
    }

    @Override
    public void frear(int decremento) throws Exception {
        if (velocidade - decremento < 0) {
            throw new Exception("Trem não pode ter velocidade negativa.");
        }
        velocidade -= decremento;
    }

    @Override
    public int getVelocidade() {
        return velocidade;
    }

    @Override
    public String getNome() {
        return "Trem";
    }

}
