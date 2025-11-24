import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Concesionaria con = new Concesionaria();

        try {
            Vehiculo camion = new Camion("drgdf", "fsdgjndfg", 1850, 8000.00, 256);
            con.agregarVehiculo(camion);

            con.obtenerVehiculoMasCaro();
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Vehiculo moto = new Moto("yamaha", "r41", 2000,-5000.00,250);
            con.agregarVehiculo(moto);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
            con.calcularTotalImpuestos();
        } catch (IllegalStateException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
            con.agregarVehiculo(new Auto("Chevrolet", "Onix", 2020, 14000, 4));
            con.agregarVehiculo(new Auto("Hyundai", "Elantra", 2024, 23000, 5));

            con.agregarVehiculo(new Moto("Honda", "CBR", 2000, 9000, 250));
            con.agregarVehiculo(new Moto("Suzuki", "GSX", 2023, 12000, 600));

            con.agregarVehiculo(new Camion("Volvo", "FH", 2019, 80000, 20));
            con.agregarVehiculo(new Camion("Scania", "R500", 2021, 95000, 18));

            con.calcularTotalImpuestos();
            con.obtenerVehiculoMasCaro();
            con.ordenarPorPrecio();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalStateException e){
            System.out.println("Error: " + e.getMessage());
        } catch (NullPointerException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}