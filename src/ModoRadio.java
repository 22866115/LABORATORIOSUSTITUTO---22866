import java.util.ArrayList;
import java.util.List;

public class ModoRadio {

    private boolean bandaFM = true;  
    private double frecuencia = 90.0;
    private List<Double> favoritas = new ArrayList<>();

    public void cambiarBanda() {
        bandaFM = !bandaFM;
    }

    public void subir() {
        frecuencia += 0.5;
    }

    public void bajar() {
        frecuencia -= 0.5;
    }

    public void guardar() {
        if (favoritas.size() < 50) {
            favoritas.add(frecuencia);
        }
    }

    public void cargar(int pos) {
        if (pos >= 0 && pos < favoritas.size()) {
            frecuencia = favoritas.get(pos);
        }
    }

    public String info() {
        return (bandaFM ? "FM" : "AM") + " " + frecuencia;
    }
}
