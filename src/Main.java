public class Main {

    public static void main(String[] args) {

        IRadioBase radio = new RadioClaseA();  // ← cambiar SOLO ESTA LÍNEA

        radio.encender();
        radio.activarModoRadio();
        System.out.println(radio.mostrarPantalla());
    }
}
