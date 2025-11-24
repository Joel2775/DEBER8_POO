public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        if (numeroCuenta == null || numeroCuenta.isBlank()){
            throw new IllegalArgumentException("El numero de cuenta no debe ser vacio ni null");
        }
        if (titular == null || titular.isBlank()){
            throw new IllegalArgumentException("El titular no debe ser vacio ni null");
        }
        if (saldo < 0){
            throw new IllegalArgumentException("El saldo no debe ser negativo");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto){
        saldo += monto;
        System.out.println("Deposito Exitoso. La cuenta de: " + titular + " tiene un saldo total de: " + saldo);
    }

    public void retirar(double monto) throws SaldoInsuficienteException{
        if (saldo < monto){
            throw new SaldoInsuficienteException("Saldo insuficiente " + saldo);
        }
        saldo -= monto;
        System.out.println("Retiro Exitoso. La cuenta de: " + titular + " tiene un saldo total de: " + saldo);
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
