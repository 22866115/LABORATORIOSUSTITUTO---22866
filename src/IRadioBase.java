public interface IRadioBase {
    void encender();
    void apagar();
    void subirVolumen();
    void bajarVolumen();

    void activarModoRadio();
    void activarModoReproduccion();
    void activarModoTelefono();
    void activarModoProductividad();

    String mostrarPantalla();
}
