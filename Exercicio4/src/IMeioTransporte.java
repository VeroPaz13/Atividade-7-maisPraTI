public interface IMeioTransporte {
    void acelerar(int incremento) throws Exception;

    void frear(int decremento) throws Exception;

    int getVelocidade();
    String getNome();

}
