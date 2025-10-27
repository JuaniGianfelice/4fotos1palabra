package src.model.impl;

import java.awt.Image;
import javax.swing.ImageIcon;

public class Imagen {

    private String descripcion;
    private String rutaArchivo;

    public Imagen(String descripcion, String rutaArchivo) {
        this.descripcion = descripcion;
        this.rutaArchivo = rutaArchivo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // Devuelve un ImageIcon escalado
    public ImageIcon getIcon() {
        ImageIcon originalIcon = new ImageIcon(rutaArchivo); // ruta relativa al proyecto
        Image scaled = originalIcon.getImage().getScaledInstance(350, 300, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);

    }
}
