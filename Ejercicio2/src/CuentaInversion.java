public class CuentaInversion extends CuentaBancaria{
    private double montoMinimo;
    private double rendimientoAnual;

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double montoMinimo, double rendimientoAnual) {
        super(numeroCuenta, titular, saldo);
        if (montoMinimo <= 0){
            throw new IllegalArgumentException("Monto minimo de inversion no puede ser negativo");
        }
        if (rendimientoAnual < 0){
            throw new IllegalArgumentException("Rendimiento Anual no puede ser negativo");
        }
        this.montoMinimo = montoMinimo;
        this.rendimientoAnual = rendimientoAnual;
    }

    @Override
    public void depositar(double monto) {
        if (monto < montoMinimo){
            throw new MontoInvalidoException("El monto a depositar no debe ser menor al monto minimo");
        }
        super.depositar(monto);
    }

    public double calcularRendimiento(){
        return getSaldo() * (rendimientoAnual / 12);
    }

    public double calcularRendimiento(int meses){
        return getSaldo() * (rendimientoAnual / 12) * meses;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", montoMinimo=" + montoMinimo +
                ", rendimientoAnual=" + rendimientoAnual +
                '}';
    }

}
