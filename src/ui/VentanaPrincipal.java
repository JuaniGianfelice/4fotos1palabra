package src.ui;
import java.awt.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("4 Fotos 1 Palabra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        

        JLabel titulo = new JLabel("4 FOTOS 1 PALABRA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        add(titulo, BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(3, 1, 10, 10));
        JButton facil = new JButton("Fácil");
        JButton intermedio = new JButton("Intermedio");
        JButton dificil = new JButton("Difícil");

        botones.add(facil);
        botones.add(intermedio);
        botones.add(dificil);

        add(botones, BorderLayout.CENTER);

        facil.addActionListener(e -> iniciarJuego("facil"));
        intermedio.addActionListener(e -> iniciarJuego("intermedio"));
        dificil.addActionListener(e -> iniciarJuego("dificil"));

        setVisible(true);
    }

    private void iniciarJuego(String dificultad) {
        new Juego(this, dificultad);
        dispose();
    }
}
