import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario("SHOP-STORE");

        //•	Probar crear producto con precio negativo (PrecioInvalidoException)
        try {
            Producto p1 = new ProductoAlimenticio(Inventario.generarCodigo("Alimento"), "Arroz", 5, 10, "25/02/2026",true);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar crear producto con código vacío (IllegalArgumentException)
        try {
            Producto p = new ProductoRopa("", "Camiseta", 25, 15, "M", "Algodón");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Agregar 10 productos válidos (mix de tipos)
        try {
            ProductoElectronico pElectro1 = new ProductoElectronico(Inventario.generarCodigo("electronico"), "Laptop", 1200, 8, "Dell", 24);
            ProductoElectronico pElectro2 = new ProductoElectronico(Inventario.generarCodigo("electronico"), "Mouse", 15, 20, "Logitech", 12);
            ProductoElectronico pElectro3 = new ProductoElectronico(Inventario.generarCodigo("electronico"), "Teclado", 20, 4, "HP", 12);
            ProductoElectronico pElectro4 = new ProductoElectronico(Inventario.generarCodigo("electronico"), "Monitor", 150, 6, "AOC", 24);
            ProductoAlimenticio pAlime1 = new ProductoAlimenticio(Inventario.generarCodigo("alimento"), "Leche", 1.50, 30, "2025-10-10", true);
            ProductoAlimenticio pAlime2 = new ProductoAlimenticio(Inventario.generarCodigo("alimento"), "Pan", 0.50, 3, "2024-12-01", false);
            ProductoAlimenticio pAlime3 = new ProductoAlimenticio(Inventario.generarCodigo("alimento"), "Queso", 2.50, 1, "2025-05-05", true);
            ProductoRopa pRopa1 = new ProductoRopa(Inventario.generarCodigo("ropa"), "Camiseta", 12, 5, "M", "Algodón");
            ProductoRopa pRopa2 = new ProductoRopa(Inventario.generarCodigo("ropa"), "Pantalón", 25, 2, "L", "Jean");
            ProductoRopa pRopa3 = new ProductoRopa(Inventario.generarCodigo("ropa"), "Gorra", 10, 7, "Única", "Poliéster");

            inventario.agregarProducto(pElectro1);
            inventario.agregarProducto(pElectro2);
            inventario.agregarProducto(pElectro3);
            inventario.agregarProducto(pElectro4);
            inventario.agregarProducto(pAlime1);
            inventario.agregarProducto(pAlime2);
            inventario.agregarProducto(pAlime3);
            inventario.agregarProducto(pRopa1);
            inventario.agregarProducto(pRopa2);
            inventario.agregarProducto(pRopa3);

        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }catch (NullPointerException e){
            System.out.println("Error: " + e.getMessage());
        }

        //• Realizar ventas exitosas
        try {
            Producto pRopa1 = new ProductoRopa("ROPA-1234", "Pantalón", 25, 10, "L", "Jean");
            Producto pElectro1 = new ProductoElectronico("ELEC-5678", "usb", 10, 20, "Marvo",3);

            inventario.agregarProducto(pElectro1);
            inventario.agregarProducto(pRopa1);

            inventario.venderProducto("ROPA-1234", 2);
            inventario.venderProducto("ELEC-5678", 5);

            System.out.println(pElectro1);
            System.out.println(pRopa1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ProductoNoEncontradoException e){
            System.out.println("Error: " + e.getMessage());
        }catch (StockInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar venta con cantidad negativa (IllegalArgumentException)
        try {
            Producto pRopa1 = new ProductoRopa("ROPA-1234", "Pantalón", 25, 10, "L", "Jean");

            inventario.agregarProducto(pRopa1);

            inventario.venderProducto("ROPA-1234", -2);

            System.out.println(pRopa1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ProductoNoEncontradoException e){
            System.out.println("Error: " + e.getMessage());
        }catch (StockInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar venta con stock insuficiente (StockInsuficienteException)
        try {
            Producto pElectro11 = new ProductoElectronico("ELEC-5679", "usb", 10, 3, "Marvo",3);

            inventario.agregarProducto(pElectro11);

            inventario.venderProducto("ELEC-5679", 8);

            System.out.println(pElectro11);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StockInsuficienteException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar búsqueda de producto inexistente (ProductoNoEncontradoException)
        try {
            inventario.buscarPorCodigo(Inventario.generarCodigo("Electronico"));
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Calcular valor total del inventario
        inventario.calcularValorInventario();

        //•	Listar productos con stock < 5
        System.out.println(inventario.listarProductosBajoStock(5));

        //•	Ordenar por precio
        inventario.ordenarPorPrecio();
    }
}