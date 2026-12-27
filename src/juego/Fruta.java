package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Fruta {
    private double x;
    private double y;
    private boolean activa;
    private final Image imagen;

    public Fruta(double x, double y) {
        this.x = x;
        this.y = y;
        this.activa = true;
        this.imagen = Herramientas.cargarImagen(ConfigJuego.RUTA_FRUTA);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean isActiva() {
        return activa;
    }

    public void recolectar() {
        this.activa = false;
    }

    public void dibujar(Entorno entorno) {
        if (!activa) {
            return;
        }
        entorno.dibujarImagen(imagen, x, y, 0, ConfigJuego.ESCALA_FRUTA);
    }

    public void moverse() {
        x -= ConfigJuego.VELOCIDAD_SCROLL_BASE * 1.4;
        if (x < ConfigJuego.LIMITE_IZQUIERDO_RESPAWN) {
            x = ConfigJuego.X_RESPAWN_DERECHO + Math.random() * 300;
            y = ConfigJuego.Y_FRUTA_BASE - Math.random() * 90;
            activa = true;
        }
    }
}
