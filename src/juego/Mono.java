package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Mono {
	double x;
	double y;
	Image mono;
	boolean saltando;
	boolean subiendo;
	boolean retrocediendo;
	boolean congelado;

	public Mono(double x, double y) {
		this.x = x;
		this.y = y;
		mono = Herramientas.cargarImagen("resources/monkey.png");
		this.saltando = false;
		this.subiendo = false;
		this.retrocediendo = false;
		this.congelado = false;
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(mono, this.x, this.y, 0, 0.7);
	}

	public void saltar() {
		if (!this.saltando) {
			this.saltando = true;
			this.subiendo = true;
			this.retrocediendo = false;
		}
	}

	public void mover() {
		if (this.saltando && !this.congelado) {
			if (this.subiendo) {
				this.y -= 2;
				this.x += 0.3;
			} else {
				this.y += 2;
				this.x += 0.3;
			}
			if (this.y < 150) {
				this.subiendo = false;
			}
			if (this.y > 394) {
				this.y = 394;
				this.retrocediendo = true;
			}
			if (retrocediendo) {
				this.x -= 1;
				if (this.x < 100) {
					this.x = 100;
					this.retrocediendo = false;
					this.saltando = false;
				}
			}
		}
	}
}
