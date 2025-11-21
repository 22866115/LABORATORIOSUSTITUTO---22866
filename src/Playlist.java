import java.util.List;

public class Playlist {

    private String nombre;
    private List<Cancion> canciones;
    private int actual;

    public Playlist(String nombre, List<Cancion> canciones) {
        this.nombre = nombre;
        this.canciones = canciones;
        this.actual = 0;
    }

    public Cancion getActual() {
        return canciones.get(actual);
    }

    public void siguiente() {
        actual = (actual + 1) % canciones.size();
    }

    public void anterior() {
        actual = (actual - 1 + canciones.size()) % canciones.size();
    }

    public String getNombre() {
        return nombre;
    }
}
