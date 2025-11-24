public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no debe ser null ni estar vacio");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no debe ser null ni estar vacio");
        }
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException(" El autor no debe ser null ni estar vacio");
        }
        if (anioPublicacion < 1000 || anioPublicacion > 2025){
            throw new IllegalArgumentException("El año de publicacion no esta en el rango permitido");
        }
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.estaPrestado = estaPrestado;
    }

    public abstract double calcularMultaPorRetraso(int diasRetraso);

    public abstract double calcularTiempoMaximoPrestamo();

    public void prestar (){
        this.estaPrestado = true;
    }

    public void devolver (){
        this.estaPrestado = false;
    }

    @Override
    public String toString() {
        return "MaterialBiblioteca{" +
                "codigo='" + codigo + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anioPublicacion=" + anioPublicacion +
                ", estaPrestado=" + estaPrestado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isEstaPrestado() {
        return estaPrestado;
    }

    public void setEstaPrestado(boolean estaPrestado) {
        this.estaPrestado = estaPrestado;
    }
}
