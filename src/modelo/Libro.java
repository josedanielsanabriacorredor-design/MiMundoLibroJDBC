package modelo;

public class Libro {

    private int idLibro;
    private String titulo;
    private String descripcion;

    public Libro() {
    }

    public Libro(int idLibro, String titulo, String descripcion) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public Libro(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}

