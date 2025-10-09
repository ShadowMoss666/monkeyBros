package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Obstaculo {
	double x;
	double y;
	Image piedra;

	public Obstaculo(double x, double y) {
		this.x = x;
		this.y = y;
		piedra = Herramientas.cargarImagen("resources/rock.png");
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(piedra, this.x, this.y, 0, 0.10);
	}

	public void moverse() {
		this.x -= 0.5;
		if (this.x < -150) {
			this.x = 1000;
		}
	}
}
