package src.model.impl;
public class Palabra {
    private String texto;

    public Palabra(String texto) {
        this.texto = texto.toLowerCase();
    }

    public boolean esCorrecta(String intento) {
        return texto.equals(intento.toLowerCase());
    }
}
