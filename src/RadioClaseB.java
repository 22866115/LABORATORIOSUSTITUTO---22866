import java.util.List;

public class RadioClaseB implements 
        IRadioBase, IRadioRadio, IRadioReproduccion, IRadioTelefono,
        IRadioProductividadB, ITelefonoB {

    private boolean encendido = false;
    private int volumen = 10;

    private ModoRadio modoRadio = new ModoRadio();
    private ModoReproduccion modoReproduccion = new ModoReproduccion();
    private ModoTelefono modoTelefono = new ModoTelefono();

    private Contacto ultimoLlamado = null;

    private String modo = "RADIO";

    @Override
    public void encender() { encendido = true; }

    @Override
    public void apagar() { encendido = false; }

    @Override
    public void subirVolumen() { volumen++; }

    @Override
    public void bajarVolumen() { volumen--; }

    @Override
    public void activarModoRadio() { modo = "RADIO"; }

    @Override
    public void activarModoReproduccion() { modo = "REPRO"; }

    @Override
    public void activarModoTelefono() { modo = "TEL"; }

    @Override
    public void activarModoProductividad() { modo = "PROD"; }

    @Override
    public String mostrarPantalla() {
        return "Clase B - Modo: " + modo;
    }

    // -------------------- RADIO
    public void cambiarBanda() { modoRadio.cambiarBanda(); }
    public void subirEmisora() { modoRadio.subir(); }
    public void bajarEmisora() { modoRadio.bajar(); }
    public void guardarEmisora() { modoRadio.guardar(); }
    public void cargarEmisora(int pos) { modoRadio.cargar(pos); }

    // -------------------- REPRODUCCIÓN
    public void seleccionarPlaylist(String nombre) { modoReproduccion.seleccionarPlaylist(nombre); }
    public void siguienteCancion() { modoReproduccion.siguiente(); }
    public void anteriorCancion() { modoReproduccion.anterior(); }
    public String infoCancion() { return modoReproduccion.infoCancion(); }

    // -------------------- TELÉFONO
    public void conectarTelefono() { modoTelefono.conectar(); }

    public void desconectarTelefono() { modoTelefono.desconectar(); }

    public List<Contacto> mostrarContactos() { return modoTelefono.getContactos(); }

    public void llamarA(String nombre) { 
        modoTelefono.llamar(nombre);
        for (Contacto c : modoTelefono.getContactos()) {
            if (c.nombre.equals(nombre)) {
                ultimoLlamado = c;
            }
        }
    }

    public void finalizarLlamada() { modoTelefono.finalizar(); }

    // -------------------- PRODUCTIVIDAD (Clase B)
    public void verTarjetasPresentacion() {
        System.out.println("Mostrando tarjetas de presentación...");
    }

    // Extra clase B
    public void llamarUltimoContacto() {
        if (ultimoLlamado != null) {
            System.out.println("Llamando nuevamente a " + ultimoLlamado.nombre);
        } else {
            System.out.println("No existe último contacto registrado.");
        }
    }
}
