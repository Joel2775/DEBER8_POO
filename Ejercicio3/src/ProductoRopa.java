public class ProductoRopa extends Producto {
    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precioBase, int stock, String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        if (talla == null || talla.isBlank()){
            throw new IllegalArgumentException("La talla no puede ser null ni estar vacio");
        }
        if (material == null || material.isBlank()){
            throw new IllegalArgumentException("El material no puede ser null ni estar vacio");
        }
        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", talla='" + talla + '\'' +
                ", material='" + material + '\'' +
                '}';
    }
}
