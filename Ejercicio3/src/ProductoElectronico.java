public class ProductoElectronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock, String marca, int garantiaMeses) {
        super(codigo, nombre, precioBase, stock);
        if (marca == null || marca.isBlank()){
            throw new IllegalArgumentException("El marca no puede ser null ni estar vacio");
        }
        if (garantiaMeses < 0){
            throw new IllegalArgumentException("Los meses de la garantia no puede ser negativos");
        }
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    public boolean aplicarGarantia(){
        return garantiaMeses == 12;
    }

    public double aplicarGarantia(int mesesExtras){
        if (mesesExtras < 0){
            throw new IllegalArgumentException("Los meses extras de la garantia no puede ser negativos");
        }
        final double costoAdicional = 5.0;
        return (mesesExtras * costoAdicional);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", marca='" + marca + '\'' +
                ", garantiaMeses=" + garantiaMeses +
                '}';
    }

}
