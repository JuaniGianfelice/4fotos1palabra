package src.model.impl;

import java.util.ArrayList;
import java.util.List;

public class Nivel {

    private String pista;
    private String ayuda;
    private Palabra palabraCorrecta;
    private Imagen[] imagenes;

    // Constructor que recibe descripciones y rutas de imagen
    public Nivel(String pista, String ayuda, String palabra, String[] descripciones, String[] rutas) {
        this.pista = pista;
        this.ayuda = ayuda;
        this.palabraCorrecta = new Palabra(palabra);
        this.imagenes = new Imagen[4];
        for (int i = 0; i < 4; i++) {
            this.imagenes[i] = new Imagen(descripciones[i], rutas[i]);
        }
    }

    public String getPista() {
        return pista;
    }

    public String getAyuda() {
        return ayuda;
    }

    public Imagen[] getImagenes() {
        return imagenes;
    }

    public boolean verificar(String respuesta) {
        return palabraCorrecta.esCorrecta(respuesta);
    }

    // Crear niveles de ejemplo
    public static List<Nivel> crearNiveles(String dificultad) {
        List<Nivel> lista = new ArrayList<>();

        switch (dificultad) {
            case "facil" -> {
                lista.add(new Nivel(
                        "Animal",
                        "Tiene bigotes y maúlla",
                        "Gato",
                        new String[]{"Un ratón", "Una cama", "Un gato", "Un ovillo de lana"},
                        new String[]{"assets/img1.jpg", "assets/img2.jpg", "assets/img3.jpg", "assets/img4.jpg"}
                ));

                lista.add(new Nivel(
                        "Fruta",
                        "Es amarilla y se pela",
                        "Banana",
                        new String[]{"Un mono", "Una Cascaz", "Un racimo", "Una cáscara"},
                        new String[]{"assets/img5.jpg", "assets/img6.jpg", "assets/img7.jpg", "assets/img8.jpg"}
                ));

                lista.add(new Nivel(
                        "Bebida",
                        "Es marrón y se toma caliente",
                        "Café",
                        new String[]{"Una taza", "Granos marrones", "Una máquina espresso", "Una cucharita"},
                        new String[]{"assets/img9.jpg", "assets/img10.jpg", "assets/img11.jpg", "assets/img12.jpg"}
                ));

                lista.add(new Nivel(
                        "Estrella",
                        "Nos da la luz del día",
                        "Sol",
                        new String[]{"Playa", "Anteojos de Sol", "Amanecer", "Cielo despejado"},
                        new String[]{"assets/img13.jpg", "assets/img14.jpg", "assets/img15.jpg", "assets/img16.jpg"}
                ));

                lista.add(new Nivel(
                        "Vestimenta",
                        "Tipo de calzado",
                        "Zapato",
                        new String[]{"Cordones", "Huella de Zapato", "Lustrador de Zapatos", "Hombre Trajeado"},
                        new String[]{"assets/img17.jpg", "assets/img18.jpg", "assets/img19.jpg", "assets/img20.jpg"}
                ));

            }

            case "intermedio" -> {
                lista.add(new Nivel(
                        "Transporte",
                        "Tiene dos ruedas y pedales",
                        "Bicicleta",
                        new String[]{"Un casco", "Una rueda", "Una cadena", "Una persona pedaleando"},
                        new String[]{"assets/img21.jpg", "assets/img22.jpg", "assets/img23.jpg", "assets/img24.jpg"}
                ));

                lista.add(new Nivel(
                        "Tecnología",
                        "Sirve para comunicarse",
                        "Teléfono",
                        new String[]{"Una llamada", "Un celular", "Telefono viejo", "Un mensaje"},
                        new String[]{"assets/img25.jpg", "assets/img26.jpg", "assets/img27.jpg", "assets/img28.jpg"}
                ));

                lista.add(new Nivel(
                        "Instrumento",
                        "Tiene cuerdas y se rasguea",
                        "Guitarra",
                        new String[]{"Un músico", "Un escenario", "Una púa", "Cuerdas metálicas"},
                        new String[]{"assets/img29.jpg", "assets/img30.jpg", "assets/img31.jpg", "assets/img32.jpg"}
                ));

                lista.add(new Nivel(
                        "Transporte",
                        "Transporte Aereo",
                        "Avión",
                        new String[]{"Pista de aterrizaje", "Maletas", "Cabina de piloto", "Luz de alas"},
                        new String[]{"assets/img33.jpg", "assets/img34.jpg", "assets/img35.jpg", "assets/img36.jpg"}
                ));

                lista.add(new Nivel(
                        "Complemento",
                        "Marca la hora",
                        "Reloj",
                        new String[]{"Agujas", "Reloj de arena", "00:00", "Reloj de sol"},
                        new String[]{"assets/img37.jpg", "assets/img38.jpg", "assets/img39.jpg", "assets/img40.jpg"}
                ));

            }

            case "dificil" -> {
                lista.add(new Nivel(
                        "Física",
                        "Descubrimiento de Newton",
                        "Gravedad",
                        new String[]{"Manzanas", "Astronauta", "Ecuacion de gravedad", "Curvatura Espacial"},
                        new String[]{"assets/img41.jpg", "assets/img42.jpg", "assets/img43.jpg", "assets/img44.jpg"}
                ));
                lista.add(new Nivel(
                        "Naturaleza",
                        "Sale después de la lluvia",
                        "Arcoiris",
                        new String[]{"Lluvia", "Duende", "Colores", "Iris"},
                        new String[]{"assets/img45.jpg", "assets/img46.jpg", "assets/img47.jpg", "assets/img48.jpg"}
                ));
                lista.add(new Nivel(
                        "Profesión",
                        "Opera en hospitales",
                        "Cirujano",
                        new String[]{"Bisturí", "Guantes", "Paciente", "Mesa de operaciones"},
                        new String[]{"assets/img49.jpg", "assets/img50.jpg", "assets/img51.jpg", "assets/img52.jpg"}
                ));
                lista.add(new Nivel(
                        "Espacio",
                        "Planeta rojo",
                        "Marte",
                        new String[]{"Astronauta", "Planeta rojo", "Rocas", "Cráteres"},
                        new String[]{"assets/img53.jpg", "assets/img54.jpg", "assets/img55.jpg", "assets/img56.jpg"}
                ));
                lista.add(new Nivel(
                        "Física",
                        "Capacidad de la materia",
                        "Energía",
                        new String[]{"Cableado", "Rayo", "Panel solar", "Molinos de viento"},
                        new String[]{"assets/img57.jpg", "assets/img58.jpg", "assets/img59.jpg", "assets/img60.jpg"}
                ));
            }
        }

        return lista;
    }
}
