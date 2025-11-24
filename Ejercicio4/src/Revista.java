public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;
    private String mesPublicacion;
    private boolean esEspecializada;

    public Revista(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int numeroEdicion, String mesPublicacion, boolean esEspecializada) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);
        if (numeroEdicion < 0){
            throw new IllegalArgumentException("El numero de edicion no puede ser negativo");
        }
        if (mesPublicacion == null || mesPublicacion.isBlank()){
            throw new IllegalArgumentException("El mes de publicacion no debe ser null ni estar vacio");
        }
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
        this.esEspecializada = esEspecializada;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0){
            throw new IllegalArgumentException("El cantidad de dias de retraso no puede ser negativo");
        }
        if (esEspecializada){
            return diasRetraso * 2.0;
        }
        return diasRetraso * 0.75;
    }

    @Override
    public double calcularTiempoMaximoPrestamo() {
        if (esEspecializada){
            return 5;
        }
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", numeroEdicion=" + numeroEdicion +
                ", mesPublicacion='" + mesPublicacion + '\'' +
                ", esEspecializada=" + esEspecializada +
                '}';
    }
}
