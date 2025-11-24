public class Auto extends Vehiculo{
    private int numeroPuertas;

    public Auto(String marca, String modelo, int año, double precio, int numeroPuertas) {
        super(marca, modelo, año, precio);
        if (numeroPuertas < 0){
            throw new IllegalArgumentException("EL numero de puertas no puede ser negativo");
        }
        this.numeroPuertas = numeroPuertas;
    }

    public Auto(String marca, String modelo, int año, double precio) {
        super(marca, modelo, año, precio);
        this.numeroPuertas = 4;
    }

    @Override
    public double calcularImpuestoCirculacion() {
        return getPrecio() * 0.05;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", numeroPuertas='" + numeroPuertas +
                '}';
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }
}
