public class Libro extends MaterialBiblioteca {
    private int numPaginas;
    private String editorial;
    private boolean esDigital;

    public Libro(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int numPaginas, String editorial, boolean esDigital) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);
        if (numPaginas <= 0){
            throw new IllegalArgumentException("El numero de paginas no puede ser negativo");
        }
        if (editorial == null || editorial.isBlank()){
            throw new IllegalArgumentException("El editorial no debe ser null ni estar vacio");
        }
        this.numPaginas = numPaginas;
        this.editorial = editorial;
        this.esDigital = esDigital;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0){
            throw new IllegalArgumentException("El cantidad de dias de retraso no puede ser negativo");
        }
        if (esDigital){
            return diasRetraso * 0.5;
        }
        return diasRetraso * 1.0;
    }

    @Override
    public double calcularTiempoMaximoPrestamo() {
        if (esDigital){
            return 7;
        }
        return 15;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", numPaginas=" + numPaginas +
                ", editorial='" + editorial + '\'' +
                ", esDigital=" + esDigital +
                '}';
    }

}
