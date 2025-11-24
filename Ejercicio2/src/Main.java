
public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Pichincha");

        //cuenta con titular vacío
        try {
            CuentaBancaria cc = new CuentaCorriente(Banco.generarNumeroCuenta()," ", 800.00, 1000);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        //crear cuenta con saldo negativo
        try {
            CuentaAhorros ca = new CuentaAhorros(Banco.generarNumeroCuenta(), "Joel", -800.00, 1);
            banco.abrirCuenta(ca);
            System.out.println(ca);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Agregar 6 cuentas válidas (2 de cada tipo)
        try {
            CuentaAhorros ca1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Ana", 500, 0.02);
            CuentaAhorros ca2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Luis", 1000, 0.03);
            CuentaCorriente cc1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "María", 200, 300);
            CuentaCorriente cc2 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Pedro", 50, 100);
            CuentaInversion ci1 = new CuentaInversion(Banco.generarNumeroCuenta(), "Sofía", 1000, 100, 0.12);
            CuentaInversion ci2 = new CuentaInversion(Banco.generarNumeroCuenta(), "Carlos", 500, 50, 0.08);


            banco.abrirCuenta(ca1);
            banco.abrirCuenta(ca2);
            banco.abrirCuenta(cc1);
            banco.abrirCuenta(cc2);
            banco.abrirCuenta(ci1);
            banco.abrirCuenta(ci2);

            ca1.retirar(300);
            cc1.depositar(200);
            ci1.depositar(600);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (SaldoInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
            CuentaAhorros ca1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Ana", 500, 0.02);
            ca1.retirar(800);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (SaldoInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        //transferencia exitosa y fallida
        try {
            CuentaAhorros ca2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Luis", 1000, 0.03);
            CuentaCorriente cc1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "María", 200, 300);
            banco.transferir(ca2.getNumeroCuenta(), cc1.getNumeroCuenta(), 100);
            System.out.println("Transferencia exitosa entre " + ca2.getNumeroCuenta() + " -> " + cc1.getNumeroCuenta());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SaldoInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
            CuentaCorriente cc1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "María", 200, 300);
            banco.transferir("0000000000", cc1.getNumeroCuenta(), 100);
            System.out.println("Transferencia exitosa entre " + "0000000000" + " -> " + cc1.getNumeroCuenta());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SaldoInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        //monto negativo (MontoInvalidoException)
        try {
            CuentaAhorros ca1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Ana", 500, 0.02);
            CuentaAhorros ca2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Luis", 1000, 0.03);
            banco.transferir(ca1.getNumeroCuenta(), ca2.getNumeroCuenta(), -10);
        } catch (MontoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Calcular saldo total del banco
        try {
            banco.obtenerSaldoTotal();
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Aplicar intereses y probar CuentaInactivaException
        try {
            CuentaBancaria cuentaInactiva = new CuentaAhorros(Banco.generarNumeroCuenta(), "Jose", 0, 0.5);
            banco.abrirCuenta(cuentaInactiva);
            banco.aplicarInteresesAhorros();
        } catch (CuentaInactivaException e){
            System.out.println("Error: " + e.getMessage());
        }

        banco.ordenarPorSaldo();
    }
}