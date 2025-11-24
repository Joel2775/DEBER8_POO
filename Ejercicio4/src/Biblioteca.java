import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<MaterialBiblioteca> catalogoLibros;
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no debe ser null ni estar vacio");
        }
        this.catalogoLibros = new ArrayList<>();
        this.nombre = nombre;
    }

    public static boolean  validarCodigo(String codigo) throws CodigoInvalidoException{
        if (!(codigo.startsWith("LIB-") || codigo.startsWith("REV-") || codigo.startsWith("DVD-"))){
            throw new CodigoInvalidoException("Formato incorrecto. Debe empezar con LIB-XXX, REV-XXX o DVD-XXX");
        }
        return true;
    }

    public static String generarCodigoAleatorio(String tipo){
        String codigo = "";
        for (int i = 0; i < 3; i++) {
            codigo += String.valueOf((int) (Math.random() * 10));
        }
        if (tipo.equalsIgnoreCase("Libro")){
            return "LIB-"+codigo;
        }
        if (tipo.equalsIgnoreCase("Revista")){
            return "REV-"+codigo;
        }
        return "DVD-"+codigo;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException{
        if (m == null){
            throw new NullPointerException("El material no debe ser null");
        }
        if (Biblioteca.validarCodigo(m.getCodigo())){
            catalogoLibros.add(m);
            System.out.println("Material: " + m.getTitulo() +" ingresado correctamente");
        }
    }

    public MaterialBiblioteca buscarMaterial(String codigo) throws MaterialNoEncontradoException {
        for (MaterialBiblioteca material: catalogoLibros){
            if (material.getCodigo().equals(codigo)){
                return material;
            }
        }
        throw new MaterialNoEncontradoException("Material con código " + codigo + " no encontrado");
    }

    public void prestarMaterial(String codigo) throws MaterialNoDisponibleException, MaterialNoEncontradoException{
        MaterialBiblioteca material = buscarMaterial(codigo);
        if (material.isEstaPrestado()){
            throw new MaterialNoDisponibleException("El material ya ha sido prestado");
        }
        material.prestar();
        System.out.println("El material " + material.getTitulo() + " se presto ");
    }

    public double devolverMaterial(String codigo, int diasRetraso) throws MaterialNoEncontradoException{
        if (diasRetraso < 0){
            throw new IllegalArgumentException("Los dias de retarso no deben ser negativos");
        }
        MaterialBiblioteca material = buscarMaterial(codigo);

        material.devolver();

        return material.calcularMultaPorRetraso(diasRetraso);
    }

    public void listarMaterialesDisponibles(){
        for (MaterialBiblioteca material: catalogoLibros){
            if (!material.isEstaPrestado()){
                System.out.println(material);
            }
        }
    }

    public void ordenarPorAnio(){
        int tamaño = catalogoLibros.size();
        for (int i = 0; i < tamaño -1; i++) {
            for (int j = 0; j < tamaño -i -1; j++) {
                if (catalogoLibros.get(j).getAnioPublicacion() > catalogoLibros.get(j +1).getAnioPublicacion()){
                    MaterialBiblioteca temp = catalogoLibros.get(j);
                    catalogoLibros.set(j, catalogoLibros.get(j+1));
                    catalogoLibros.set(j+1, temp);
                }
            }
        }
        for (MaterialBiblioteca materia: catalogoLibros){
            System.out.println(materia);
        }
    }


}
