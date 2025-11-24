public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        if (tasaInteres < 0 && tasaInteres > 1){
            throw new IllegalArgumentException("la tasa de interes debe estar entre 0 y 1");
        }
        this.tasaInteres = tasaInteres;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0){
            throw new MontoInvalidoException("El monto a retirar es invalido");
        };
        super.retirar(monto);
        if (getSaldo() < 50){
            throw new SaldoInsuficienteException("Saldo es menor de 50 dolares");
        }
    }

    public void aplicarInteres(){
        double saldo = getSaldo() + (getSaldo() * tasaInteres);
        setSaldo(saldo);
        System.out.println("EL saldo con interes es de: " + getSaldo());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", tasaInteres=" + tasaInteres +
                "}";
    }
}
