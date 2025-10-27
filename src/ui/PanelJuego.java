package src.ui;

import java.awt.*;
import javax.swing.*;
import src.model.impl.Imagen;
import src.model.impl.Nivel;

public class PanelJuego extends JPanel {
    private Juego juego;
    private JLabel lblVidas, lblCategoria;
    private JTextField txtRespuesta;
    private JButton btnEnviar, btnPista;
    private JLabel[] lblImagenes;

    public PanelJuego(Juego juego) {
        this.juego = juego;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior con vidas
        JPanel top = new JPanel(new GridLayout(1, 2));
        lblVidas = new JLabel("Vidas: 3");
        lblVidas.setHorizontalAlignment(SwingConstants.LEFT);
        top.add(lblVidas);
        add(top, BorderLayout.NORTH);

        // Panel central con imágenes
        JPanel imagenesPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        lblImagenes = new JLabel[4];
        for (int i = 0; i < 4; i++) {
            lblImagenes[i] = new JLabel("", SwingConstants.CENTER);
            lblImagenes[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            lblImagenes[i].setPreferredSize(new Dimension(150, 150));
            lblImagenes[i].setHorizontalAlignment(SwingConstants.CENTER);
            lblImagenes[i].setVerticalAlignment(SwingConstants.CENTER);
            imagenesPanel.add(lblImagenes[i]);
        }
        add(imagenesPanel, BorderLayout.CENTER);

        // Panel inferior con categoría, respuesta y botones
        JPanel bottom = new JPanel(new GridLayout(3, 1, 5, 5));
        lblCategoria = new JLabel("", SwingConstants.CENTER);
        txtRespuesta = new JTextField();
        btnEnviar = new JButton("Enviar");
        btnPista = new JButton("Pista");

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnEnviar);
        botones.add(btnPista);

        bottom.add(lblCategoria);
        bottom.add(txtRespuesta);
        bottom.add(botones);

        add(bottom, BorderLayout.SOUTH);

        // Acciones de botones
        btnEnviar.addActionListener(e -> {
            String respuesta = txtRespuesta.getText().trim();
            if (!respuesta.isEmpty()) {
                juego.verificarRespuesta(respuesta);
            }
        });

        btnPista.addActionListener(e -> juego.mostrarPista());

        txtRespuesta.addActionListener(e -> btnEnviar.doClick());

    }

    public void mostrarNivel(Nivel nivel, int vidas) {
        lblVidas.setText("Vidas: " + vidas);
        lblCategoria.setText("Categoría: " + nivel.getPista());
        txtRespuesta.setText("");

        for (int i = 0; i < 4; i++) {
            Imagen img = nivel.getImagenes()[i];
            ImageIcon icon = img.getIcon();
            lblImagenes[i].setIcon(icon);
            lblImagenes[i].setText("");
        }
    }
}
