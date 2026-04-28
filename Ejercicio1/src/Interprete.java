import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Interprete implements Comparable<Interprete>{

    private String nombre;
    private boolean enActivo;
    private List<Disco> discos;

    public Interprete() {
        this.discos = new ArrayList<>();
    }

    public Interprete(String nombre, boolean enActivo) {
        this.nombre = nombre;
        this.enActivo = enActivo;
        this.discos = new ArrayList<>();
    }

    public void añadirDisco(Disco disco) {
        this.discos.add(disco);
        Collections.sort(this.discos);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEnActivo() {
        return enActivo;
    }

    public void setEnActivo(boolean enActivo) {
        this.enActivo = enActivo;
    }

    public List<Disco> getDiscos() {
        return discos;
    }

    public void setDiscos(List<Disco> discos) {
        this.discos = discos;
    }

    @Override
    public String toString() {
        return "Interprete{" +
                "nombre='" + nombre + '\'' +
                ", enActivo=" + enActivo +
                ", discos=" + discos +
                '}';
    }

    @Override
    public int compareTo(Interprete otro) {
        return this.nombre.compareToIgnoreCase(otro.getNombre());
    }
}
