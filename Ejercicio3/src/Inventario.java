import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos;
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        this.productos = new ArrayList<>();
        this.nombreTienda = nombreTienda;
    }

    public static String generarCodigo(String categoria){
        String codigo = "";
        for (int i = 0; i < 4; i++) {
            codigo += (int)(Math.random() * 10) + "";
        }
        if (categoria.equalsIgnoreCase("electronico")){
            return "ELEC-"+codigo;
        } else if (categoria.equalsIgnoreCase("alimento")){
            return "ALIM-"+codigo;
        } else{
            return "ROPA-"+codigo;
        }
    }

    public void agregarProducto(Producto p){
        if (p == null ){
            throw new NullPointerException("El producto no puede ser null");
        }

        productos.add(p);
        System.out.println("Producto " + p.getNombre() +" ingresado correctamente");
    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        for (Producto pro: productos){
            if (pro.getCodigo().equals(codigo)){
                return pro;
            }
        }
        throw new ProductoNoEncontradoException("Producto con código " + codigo + " no encontrado");
    }

    public int venderProducto(String codigo, int cantidad) throws StockInsuficienteException {
        if (cantidad < 0){
            throw new IllegalArgumentException("La cantidad no de ser negativo");
        }
         Producto p = buscarPorCodigo(codigo);
        if (p.getStock() < cantidad){
            throw new StockInsuficienteException("Stock insuficiente");
        }
        p.setStock(p.getStock() - cantidad);
        return p.getStock();
    }

    public void calcularValorInventario(){
        if (productos.isEmpty()){
            throw new IllegalArgumentException("no hay productos agregados");
        }
        double total = 0.0;
        for (Producto pro: productos){
            total += (pro.getPrecioBase() * pro.getStock());
        }
        System.out.println("El total del inventario es: " + total);
    }

    public ArrayList<Producto> listarProductosBajoStock(int minimo) {
        ArrayList<Producto> listaStock = new ArrayList<>();
        for (Producto pro: productos){
            if (pro.getStock() < minimo){
                listaStock.add(pro);
            }
        }
        return listaStock;
    }

    public void ordenarPorPrecio() {
        int tamaño = productos.size();
        for (int i = 0; i < tamaño - 1; i++) {
            for (int j = 0; j < tamaño -i -1; j++) {
                if (productos.get(j).getPrecioBase() > productos.get(j+1).getPrecioBase()){
                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
        for (Producto pro: productos){
            System.out.println(pro);
        }
    }



}
