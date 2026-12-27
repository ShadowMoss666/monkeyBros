package juego;

public final class ConfigJuego {
    public static final String TITULO = "Selva Mono Capuchino - Grupo 10 - v2";
    public static final int ANCHO_VENTANA = 800;
    public static final int ALTO_VENTANA = 600;

    public static final String RUTA_FONDO = "resources/jungleBackground.png";
    public static final String RUTA_ARBOL = "resources/jungleTree.png";
    public static final String RUTA_MONO = "resources/monkey.png";
    public static final String RUTA_OBSTACULO = "resources/rock.png";
    public static final String RUTA_ENEMIGO = "resources/enemigo.png";
    public static final String RUTA_FRUTA = "resources/fruta.png";
    public static final String RUTA_PROYECTIL = "resources/proyectil.png";

    public static final double ESCALA_FONDO = 2.35;
    public static final double ESCALA_ARBOL = 0.5;
    public static final double ESCALA_MONO = 0.7;
    public static final double ESCALA_OBSTACULO = 0.10;
    public static final double ESCALA_ENEMIGO = 0.5;
    public static final double ESCALA_FRUTA = 0.07;

    public static final double VELOCIDAD_SCROLL_BASE = 0.5;
    public static final double VELOCIDAD_FONDO = 1.0;

    public static final double X_INICIAL_MONO = 100.0;
    public static final double Y_SUELO_MONO = 394.0;
    public static final double Y_TECHO_SALTO = 150.0;
    public static final double VELOCIDAD_SALTO_Y = 2.0;
    public static final double AVANCE_SALTO_X = 0.3;
    public static final double RETROCESO_X = 1.0;

    public static final int VIDAS_INICIALES_MONO = 3;
    public static final int COOLDOWN_DANIO_TICKS = 45;

    public static final double Y_ARBOL_SUPERIOR = 280.0;
    public static final double Y_OBSTACULO = 440.0;
    public static final double Y_ENEMIGO = 425.0;
    public static final double Y_FRUTA_BASE = 320.0;
    public static final double LIMITE_IZQUIERDO_RESPAWN = -150.0;
    public static final double X_RESPAWN_DERECHO = 1000.0;

    public static final double VELOCIDAD_PIEDRA_X = 7.0;
    public static final int PUNTOS_ENEMIGO = 100;
    public static final int PUNTOS_FRUTA = 50;

    private ConfigJuego() {
    }
}
