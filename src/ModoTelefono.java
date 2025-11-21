import java.util.ArrayList;
import java.util.List;

public class ModoTelefono {

    private List<Contacto> contactos = new ArrayList<>();
    private boolean conectado = false;
    private Contacto enLlamada = null;

    public void agregarContacto(Contacto c) {
        contactos.add(c);
    }

    public void conectar() {
        conectado = true;
    }

    public void desconectar() {
        conectado = false;
    }

    public List<Contacto> getContactos() {
        return contactos;
    }

    public void llamar(String nombre) {
        for (Contacto c : contactos) {
            if (c.nombre.equals(nombre)) {
                enLlamada = c;
            }
        }
    }

    public void finalizar() {
        enLlamada = null;
    }
}
