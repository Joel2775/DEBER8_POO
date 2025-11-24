public class CuentaCorriente extends CuentaBancaria {
    private double limiteCredito;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limiteCredito) {
        super(numeroCuenta, titular, saldo);
        if (limiteCredito < 0){
            throw new IllegalArgumentException("el limite de credito no debe ser negativo");
        }
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0){
            throw new MontoInvalidoException("El monto a retirar es invalido");
        };
        if (monto > (getSaldo()+limiteCredito)){
            throw new SaldoInsuficienteException("Saldo Insuficiente");
        }
        super.retirar(monto);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", limiteCredito=" + limiteCredito +
                '}';
    }

}
