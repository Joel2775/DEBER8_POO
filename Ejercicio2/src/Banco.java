import java.util.ArrayList;

public class Banco {
    private ArrayList<CuentaBancaria> cuentas;
    private String nombre;

    public Banco(String nombre) {
        if (nombre.isBlank()){
            throw new IllegalArgumentException("El nombre puede ser vavio");
        }
        this.cuentas = new ArrayList<>();
        this.nombre = nombre;
    }

    public static String generarNumeroCuenta() {
        String numero = "";
        for (int i = 0; i < 10; i++) {
            numero += String.valueOf((int) (Math.random() * 10));
        }
        return numero;
    }

    public void abrirCuenta(CuentaBancaria cuenta){
        if (cuenta == null){
            throw new NullPointerException("La cuenta banacaria no puede ser null");
        }
        cuentas.add(cuenta);
        System.out.println("Cuenta abierta correctamente");
    }

    public void transferir (String origen, String destino, double monto) throws SaldoInsuficienteException {
        if (monto < 0){
            throw new MontoInvalidoException("Elmonto a transferir no puede ser negativo");
        }
        CuentaBancaria cuentaOrigen = null;
        CuentaBancaria cuentaDestino = null;
        for (CuentaBancaria cuenta: cuentas){
            if (cuenta.getNumeroCuenta().equals(origen)){
                cuentaOrigen = cuenta;
            }
            if (cuenta.getNumeroCuenta().equals(destino)){
                cuentaDestino = cuenta;
            }
        }

        if (cuentaOrigen == null) {
            throw new IllegalArgumentException("La cuenta origen no existe");
        }
        if (cuentaDestino == null) {
            throw new IllegalArgumentException("La cuenta destino no existe");
        }

        cuentaOrigen.retirar(monto);
        cuentaDestino.depositar(monto);
    }

    public void aplicarInteresesAhorros(){
        for (CuentaBancaria cuenta: cuentas){
            if (cuenta instanceof CuentaAhorros) {
                CuentaAhorros cuentaAhorros = (CuentaAhorros) cuenta;
                if (cuentaAhorros.getSaldo() == 0) {
                    throw new CuentaInactivaException("La cuenta esta inactiva.");
                }
                cuentaAhorros.aplicarInteres();
            }
        }
        for (CuentaBancaria cuenta: cuentas){
            System.out.println(cuenta);
        }
    }

    public void obtenerSaldoTotal(){
        double saldoTotal = 0.0;
        if (cuentas.isEmpty()){
            throw new IllegalStateException("No hay cuentas agregadas.");
        }
        for (CuentaBancaria cuenta: cuentas){
            saldoTotal += cuenta.getSaldo();
        }
        System.out.println("El saldo total de todas las cuentas es:" + saldoTotal);
    }

    public void ordenarPorSaldo(){
        if (cuentas.isEmpty()){
            throw new IllegalStateException("No hay cuentas agregadas.");
        }
        int tamaño = cuentas.size();
        for (int i = 0; i < tamaño - 1; i++) {
            for (int j = 0; j < tamaño - i - 1; j++) {
                if (cuentas.get(j).getSaldo() > cuentas.get(j + 1).getSaldo()) {
                    CuentaBancaria temp = cuentas.get(j);
                    cuentas.set(j, cuentas.get(j + 1));
                    cuentas.set(j + 1, temp);
                }
            }
        }
        for (CuentaBancaria c : cuentas) {
            System.out.println(c);
        }
    }
}
