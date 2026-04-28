public class Disco implements Comparable<Disco> {

    private String titulo;
    private int añoEdicion;
    private long duracion;

    public Disco() {
    }

    public Disco(String titulo, int añoEdicion, long duracion) {
        this.titulo = titulo;
        this.añoEdicion = añoEdicion;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAñoEdicion() {
        return añoEdicion;
    }

    public void setAñoEdicion(int añoEdicion) {
        this.añoEdicion = añoEdicion;
    }

    public long getDuracion() {
        return duracion;
    }

    public void setDuracion(long duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "Disco{" +
                "titulo='" + titulo + '\'' +
                ", añoEdicion=" + añoEdicion +
                ", duracion=" + duracion +
                '}';
    }

    @Override
    public int compareTo(Disco otro) {
        return Integer.compare(this.añoEdicion, otro.añoEdicion);
    }
}
