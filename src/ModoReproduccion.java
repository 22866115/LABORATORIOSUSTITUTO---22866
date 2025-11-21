import java.util.HashMap;

public class ModoReproduccion {

    private HashMap<String, Playlist> playlists = new HashMap<>();
    private Playlist actual;

    public void agregarPlaylist(Playlist p) {
        playlists.put(p.getNombre(), p);
    }

    public void seleccionarPlaylist(String nombre) {
        actual = playlists.get(nombre);
    }

    public void siguiente() {
        if (actual != null) actual.siguiente();
    }

    public void anterior() {
        if (actual != null) actual.anterior();
    }

    public String infoCancion() {
        if (actual == null) return "Sin canción seleccionada";
        Cancion c = actual.getActual();
        return c.nombre + " - " + c.autor + " (" + c.genero + ")";
    }
}
