package src.ui;
import java.util.List;
import javax.swing.*;
import src.model.impl.Nivel;

public class Juego {
    private int vidas;
    private List<Nivel> niveles;
    private int nivelActual;
    private JFrame ventana;
    private PanelJuego panelJuego;

    public Juego(JFrame anterior, String dificultad) {
        vidas = 3;
        niveles = Nivel.crearNiveles(dificultad);
        nivelActual = 0;

        ventana = new JFrame("4 Fotos 1 Palabra - " + dificultad.toUpperCase());
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(600, 500);
        ventana.setLocationRelativeTo(null);
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);


        panelJuego = new PanelJuego(this);
        ventana.add(panelJuego);
        ventana.setVisible(true);

        mostrarNivelActual();
    }

    public void mostrarNivelActual() {
        if (nivelActual < niveles.size()) {
            panelJuego.mostrarNivel(niveles.get(nivelActual), vidas);
        } else {
            mostrarFin("Felicitaciones, Ganaste! 🎉");
        }
    }

    public void verificarRespuesta(String respuesta) {
        Nivel nivel = niveles.get(nivelActual);
        if (nivel.verificar(respuesta)) {
            JOptionPane.showMessageDialog(ventana, "Correcto! ✅");
            nivelActual++;
            mostrarNivelActual();
        } else {
            vidas--;
            if (vidas <= 0) {
                mostrarFin("Perdiste todas tus vidas. 😢");
            } else {
                JOptionPane.showMessageDialog(ventana, "Incorrecto! ❌\nRevisa la ortografía o pruba con otra palabra.\nVidas restantes: " + vidas);
                mostrarNivelActual();
            }
        }
    }

    public void mostrarPista() {
        Nivel nivel = niveles.get(nivelActual);
        JOptionPane.showMessageDialog(ventana, "Pista: " + nivel.getAyuda());
    }

    private void mostrarFin(String mensaje) {
        JOptionPane.showMessageDialog(ventana, mensaje);
        ventana.dispose();
        new VentanaPrincipal();
    }
}
