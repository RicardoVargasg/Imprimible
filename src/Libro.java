public class Libro implements Imprimible {
    private String titulo;
    private String autor;

    public Libro(String autor, String titulo) {
        this.autor = autor;
        this.titulo = titulo;
    }

    @Override
    public void imprimir() {
        System.out.println("LIBRO:");
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
    }
}
