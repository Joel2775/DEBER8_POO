public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock, String fechaVencimiento, boolean requiereRefrigeracion) {
        super(codigo, nombre, precioBase, stock);
        if (fechaVencimiento.isBlank()){
            throw new IllegalArgumentException("La fecha de vencimiento no debe estar vacio");
        }
        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase();
    }

    @Override
    public String toString() {
        return super.toString() +
                ", fechaVencimiento='" + fechaVencimiento + '\'' +
                ", requiereRefrigeracion=" + requiereRefrigeracion +
                '}';
    }

}
