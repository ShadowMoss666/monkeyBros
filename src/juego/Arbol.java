package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Arbol {
	private double x;
	private final double y;
	private final Image imagen;

	public Arbol(double x, double y) {
		this.x = x;
		this.y = y;
		this.imagen = Herramientas.cargarImagen(ConfigJuego.RUTA_ARBOL);
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(imagen, x, y, 0, ConfigJuego.ESCALA_ARBOL);
	}

	public void moverse() {
		x -= ConfigJuego.VELOCIDAD_SCROLL_BASE;
		if (x < ConfigJuego.LIMITE_IZQUIERDO_RESPAWN) {
			x = ConfigJuego.X_RESPAWN_DERECHO;
		}
	}
}
