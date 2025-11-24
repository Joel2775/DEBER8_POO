public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int año;
    private double precio;

    public Vehiculo(String marca, String modelo, int año, double precio) {
        if (marca == null || marca.isEmpty()){
            throw new IllegalArgumentException("La marca del vehiuclo no puede ser nulo ni estar vacio");
        }
        if (modelo == null || modelo.isEmpty()){
            throw new IllegalArgumentException("El modelo del vehiuclo no puede ser nulo ni estar vacio");
        }
        if (año < 1900 || año > 2025){
            throw new IllegalArgumentException("El año del vehiculo no esta en el rango permitido");
        }
        if (precio < 0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
    }

    public abstract double calcularImpuestoCirculacion();

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", año=" + año +
                ", precio=" + precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
