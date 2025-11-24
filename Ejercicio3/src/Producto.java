public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioBase;
    private int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("El codigo no puede ser null ni estar vacio");
        }
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede ser null ni estar vacio");
        }
        if (precioBase <= 0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (stock < 0){
            throw new IllegalArgumentException("EL stock no puede ser negativo");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return "Producto{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precioBase=" + precioBase +
                ", stock=" + stock;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
