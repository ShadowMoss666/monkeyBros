package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Enemigo {
    private double x;
    private final double y;
    private boolean activo;
    private final Image imagen;

    public Enemigo(double x, double y) {
        this.x = x;
        this.y = y;
        this.activo = true;
        this.imagen = Herramientas.cargarImagen(ConfigJuego.RUTA_ENEMIGO);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean isActivo() {
        return activo;
    }

    public void destruir() {
        this.activo = false;
    }

    public void dibujar(Entorno entorno) {
        if (!activo) {
            return;
        }
        entorno.dibujarImagen(imagen, x, y, 0, ConfigJuego.ESCALA_ENEMIGO);
    }

    public void moverse() {
        x -= ConfigJuego.VELOCIDAD_SCROLL_BASE * 2.2;
        if (x < ConfigJuego.LIMITE_IZQUIERDO_RESPAWN) {
            x = ConfigJuego.X_RESPAWN_DERECHO + Math.random() * 350;
            activo = true;
        }
    }
}
