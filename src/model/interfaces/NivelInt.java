package src.model.interfaces;

import java.util.List;
import src.model.impl.Imagen;

public interface NivelInt {
    String getPista();
    String getAyuda();
    Imagen[] getImagenes();
    boolean verificar(String respuesta);
    static List<NivelInt> crearNiveles(String dificultad) { return null; }
    
}
