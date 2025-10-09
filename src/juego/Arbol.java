package juego;

import java.awt.Color;
import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Arbol {
	double x;
	double y;
	Image arbol;

	public Arbol(double x, double y) {
		this.x = x;
		this.y = y;
		arbol = Herramientas.cargarImagen("resources/jungleTree.png");
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(arbol, this.x, this.y, 0, 0.5);
		entorno.dibujarRectangulo(x, y, 150, 10, 0, Color.ORANGE);
	}

	public void moverse() {
		this.x -= 0.5;
		if (this.x < -150) {
			this.x = 1000;
		}
	}
}
