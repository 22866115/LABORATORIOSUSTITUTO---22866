import java.util.List;

public interface IRadioTelefono {
    void conectarTelefono();
    void desconectarTelefono();

    List<Contacto> mostrarContactos();
    void llamarA(String nombre);
    void finalizarLlamada();
}
