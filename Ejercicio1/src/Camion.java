public class Camion extends Vehiculo{
    private int capacidadCarga;

    public Camion(String marca, String modelo, int año, double precio, int capacidadCarga) {
        super(marca, modelo, año, precio);
        if (capacidadCarga < 0){
            throw new IllegalArgumentException("La carag de toneladas no puede ser negativa");
        }
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public double calcularImpuestoCirculacion() {
        return (getPrecio() * 0.08) + (capacidadCarga * 50);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", capacidadCarga=" + capacidadCarga +
                '}';
    }
}
