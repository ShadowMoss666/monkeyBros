package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Proyectil {
    private double x;
    private double y;
    private boolean activa;
    private final Image imagen;

    public Proyectil(double x, double y) {
        this.x = x;
        this.y = y;
        this.activa = true;
        this.imagen = Herramientas.cargarImagen(ConfigJuego.RUTA_OBSTACULO);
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

    public void desactivar() {
        this.activa = false;
    }

    public void dibujar(Entorno entorno) {
        if (!activa) {
            return;
        }
        entorno.dibujarImagen(imagen, x, y, 0, ConfigJuego.ESCALA_OBSTACULO);
    }

    public void moverse() {
        if (!activa) {
            return;
        }
        x += ConfigJuego.VELOCIDAD_PIEDRA_X;
        if (x > ConfigJuego.ANCHO_VENTANA + 50) {
            activa = false;
        }
    }
}
