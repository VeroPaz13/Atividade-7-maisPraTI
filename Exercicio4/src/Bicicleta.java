class Bicicleta implements IMeioTransporte {
    private int velocidade = 0;
    private final int VELOCIDADE_MAX = 40;

    @Override
    public void acelerar(int incremento) throws Exception {
        if (velocidade + incremento > VELOCIDADE_MAX) {
            throw new Exception("Bicicleta não pode ultrapassar " + VELOCIDADE_MAX + " km/h");
        }
        velocidade += incremento;
    }

    @Override
    public void frear(int decremento) throws Exception {
        if (velocidade - decremento < 0) {
            throw new Exception("Bicicleta não pode ter velocidade negativa.");
        }
        velocidade -= decremento;
    }

    @Override
    public int getVelocidade() {
        return velocidade;
    }

    @Override
    public String getNome() {
        return "Bicicleta";
    }
}