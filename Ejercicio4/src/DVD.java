public class DVD extends MaterialBiblioteca {
    private int duracionMinutos;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int duracionMinutos, String genero, boolean tieneSubtitulos) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);
        if (duracionMinutos < 0){
            throw new IllegalArgumentException("El tiempo de duracion del DVD no puede ser negativo");
        }
        if (genero == null || genero.isBlank()){
            throw new IllegalArgumentException("El tipo de genero del DVD no debe ser null ni estar vacio");
        }
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.tieneSubtitulos = tieneSubtitulos;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0){
            throw new IllegalArgumentException("El cantidad de dias de retraso no puede ser negativo");
        }
        return diasRetraso * 1.50;
    }

    @Override
    public double calcularTiempoMaximoPrestamo() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", duracionMinutos=" + duracionMinutos +
                ", genero='" + genero + '\'' +
                ", tieneSubtitulos=" + tieneSubtitulos +
                '}';
    }

    public double calcularMultaPorRetraso(int diasRetraso, boolean esEstreno) {
        if (esEstreno){
            return calcularMultaPorRetraso(diasRetraso) * 2;
        }
        return calcularMultaPorRetraso(diasRetraso);
    }


}
