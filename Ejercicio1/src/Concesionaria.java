import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Concesionaria {
    private ArrayList<Vehiculo> vehiculos;

    public Concesionaria() {
        this.vehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v){
        if (v == null){
            throw new NullPointerException("El obejto no puede ser null");
        }
        vehiculos.add(v);
        System.out.println("El vehiculo fue agregado correctamente ");
    }

    public void calcularTotalImpuestos(){
        if (vehiculos.isEmpty()){
            throw new IllegalStateException("El array no puede estar vacio");
        }
        double total = 0;
        for (Vehiculo vehiculo: vehiculos){
            total = vehiculo.calcularImpuestoCirculacion();
        }
        System.out.println("\nEl total de impuestos es de: " + total);
    }

    public void obtenerVehiculoMasCaro(){
        if (vehiculos.isEmpty()){
            throw new IllegalStateException("El array no puede estar vacio");
        }
        double precioMax = 0;
        String vehiculoMasCaro = "";
        for (Vehiculo vehiculo: vehiculos) {
            if (vehiculo.getPrecio() > precioMax) {
                precioMax = vehiculo.getPrecio();
                vehiculoMasCaro = vehiculo.getMarca() + " " + vehiculo.getModelo();
            }
        }
        System.out.println("\nEl vehiculo mas caro es: " + vehiculoMasCaro + precioMax);
    }

    public void ordenarPorPrecio(){
        Collections.sort(vehiculos, Comparator.comparing(Vehiculo::getPrecio));

        System.out.println("\nVehiuclos ordenados por precio");
        for (Vehiculo v: vehiculos){
            System.out.println(v.getMarca() + " " + v.getModelo() + " " + v.getPrecio());
        }
    }
}
