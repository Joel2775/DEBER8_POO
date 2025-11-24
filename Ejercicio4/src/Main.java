
public class Main {
    public static void main(String[] args) {
        Biblioteca bibli = new Biblioteca("Biblioteca General");

        //•	Probar crear material con título vacío (IllegalArgumentException)
        try {
            MaterialBiblioteca m1 = new Libro(Biblioteca.generarCodigoAleatorio("libro"), "", "Autor", 2000, true, 200, "Editorial X", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar crear material con año < 1000 (IllegalArgumentException)
        try {
            Revista re = new Revista(Biblioteca.generarCodigoAleatorio("revista"), "Revista1", "Autor1", 900, true, 5, "Enero", true);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: : " + e.getMessage());
        }

        //•	Probar agregar material con código inválido (CodigoInvalidoException)
        try {
            Revista re = new Revista("LON-456", "Revista1", "Autor1", 1900, true, 5, "Enero", true);
            bibli.agregarMaterial(re);
        } catch (CodigoInvalidoException e) {
            System.out.println("Error: : " + e.getMessage());
        }
        //•	Agregar 8 materiales válidos (2 Libros, 2 Revistas, 2 DVDs, 2 de cualquier tipo)
        try {
            Libro libro1 = new Libro(Biblioteca.generarCodigoAleatorio("libro"), "El Quijote", "Miguel de Cervantes", 1605, true, 863, "Francisco", false);
            Libro libro2 = new Libro(Biblioteca.generarCodigoAleatorio("libro"), "Java Básico", "Autor Java", 2018, false, 350, "Editorial Java", true);
            Revista rev1 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Science Hoy", "Varios", 2021, true, 42, "Marzo", false);
            Revista rev2 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Revista Tech", "Equipo Tech", 2022, false, 10, "Julio", true);
            DVD dvd1 = new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "Película A", "Director A", 2015, false, 120, "Acción", true);
            DVD dvd2 = new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "Documental B", "Director B", 2019, true, 90, "Documental", false);
            Libro libro3 = new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Cuentos", "Autor C", 1999, false, 200, "Editorial C", false);
            Revista rev3 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "ModaHoy", "Redacción", 2020, false, 5, "Enero", false);

            // Agregar al catálogo (validación de código incluida)
            bibli.agregarMaterial(libro1);
            bibli.agregarMaterial(libro2);
            bibli.agregarMaterial(rev1);
            bibli.agregarMaterial(rev2);
            bibli.agregarMaterial(dvd1);
            bibli.agregarMaterial(dvd2);
            bibli.agregarMaterial(libro3);
            bibli.agregarMaterial(rev3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CodigoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Realizar 4 préstamos exitosos
        try {
            Libro libro1 = new Libro("LIB-001", "El Quijote", "Miguel de Cervantes", 1605, false, 863, "Francisco", false);
            Libro libro2 = new Libro("LIB-002", "Java Básico", "Autor Java", 2018, false, 350, "Editorial Java", true);
            Revista rev1 = new Revista("REV-001", "Science Hoy", "Varios", 2021, false, 42, "Marzo", false);
            Revista rev2 = new Revista("REV-002", "Revista Tech", "Equipo Tech", 2022, false, 10, "Julio", true);

            bibli.agregarMaterial(libro1);
            bibli.agregarMaterial(libro2);
            bibli.agregarMaterial(rev1);
            bibli.agregarMaterial(rev2);

            bibli.prestarMaterial("LIB-001");
            bibli.prestarMaterial("LIB-002");
            bibli.prestarMaterial("REV-001");
            bibli.prestarMaterial("REV-002");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CodigoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (MaterialNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar préstamo de material ya prestado (MaterialNoDisponibleException)
        try {
            Libro libro1 = new Libro("LIB-001", "El Quijote", "Miguel de Cervantes", 1605, true, 863, "Francisco", false);
            Libro libro2 = new Libro("LIB-002", "Java Básico", "Autor Java", 2018, true, 350, "Editorial Java", true);

            bibli.agregarMaterial(libro1);
            bibli.agregarMaterial(libro2);

            bibli.prestarMaterial("LIB-001");
            bibli.prestarMaterial("LIB-002");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CodigoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (MaterialNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //•	Probar buscar material inexistente (MaterialNoEncontradoException)
        try {
            bibli.buscarMaterial("ABC-123");
        } catch (MaterialNoEncontradoException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Devolver 2 materiales con diferentes días de retraso y mostrar multas
        try {
            double multa1 = bibli.devolverMaterial("LIB-001", 3);
            double multa2 = bibli.devolverMaterial("DVD-001", 5);
            System.out.println("Multa 1 (LIB-001): $" + multa1);
            System.out.println("Multa 2 (DVD-001): $" + multa2);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (MaterialNoEncontradoException e){
            System.out.println("Error: " + e.getMessage());
        }

        //•	Listar materiales disponibles
        bibli.listarMaterialesDisponibles();

        //•	Ordenar por año y mostrar
        bibli.ordenarPorAnio();
    }
}