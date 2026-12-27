package juego;

import java.awt.Color;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Mono {
	private double x;
	private double y;
	private int vidas;
	private int cooldownDanio;
	private int cooldownSalto;
	private boolean saltando;
	private boolean subiendo;
	private boolean retrocediendo;
	private boolean congelado;
	private final Image imagen;

	public Mono(double x, double y) {
		this.x = x;
		this.y = y;
		this.vidas = ConfigJuego.VIDAS_INICIALES_MONO;
		this.imagen = Herramientas.cargarImagen(ConfigJuego.RUTA_MONO);
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public int getVidas() {
		return vidas;
	}

	public boolean isSubiendo() {
		return subiendo;
	}

	public boolean isCongelado() {
		return congelado;
	}

	public void setCongelado(boolean congelado) {
		this.congelado = congelado;
	}

	public boolean estaVivo() {
		return vidas > 0;
	}

	public void curar(int cantidad) {
		if (cantidad > 0 && estaVivo()) {
			vidas = Math.min(ConfigJuego.VIDAS_INICIALES_MONO, vidas + cantidad);
		}
	}

	public void recibirDanio(int cantidad) {
		if (cooldownDanio > 0 || !estaVivo() || cantidad <= 0) {
			return;
		}
		vidas = Math.max(0, vidas - cantidad);
		cooldownDanio = ConfigJuego.COOLDOWN_DANIO_TICKS;
	}

	public void dibujar(Entorno entorno) {
		if (cooldownDanio > 0 && (cooldownDanio / 4) % 2 == 0) {
			return;
		}
		if (imagen != null && imagen.getWidth(null) > 0) {
			entorno.dibujarImagen(imagen, x, y, 0, ConfigJuego.ESCALA_MONO);
		} else {
			entorno.dibujarRectangulo(x, y, 35, 45, 0, Color.ORANGE);
		}
	}

	public boolean saltar() {
		if (cooldownSalto > 0) {
			return false;
		}
		if (!saltando || congelado) {
			congelado = false;
			saltando = true;
			subiendo = true;
			retrocediendo = false;
			cooldownSalto = 8;
			return true;
		}
		return false;
	}

	public void mover() {
		if (cooldownDanio > 0) {
			cooldownDanio--;
		}
		if (cooldownSalto > 0) {
			cooldownSalto--;
		}

		if (congelado) {
			x -= ConfigJuego.VELOCIDAD_SCROLL_BASE;
			if (x < ConfigJuego.X_INICIAL_MONO) {
				x = ConfigJuego.X_INICIAL_MONO;
			}
			return;
		}

		if (!saltando) {
			x = ConfigJuego.X_INICIAL_MONO;
			y = ConfigJuego.Y_SUELO_MONO;
			return;
		}

		if (subiendo) {
			y -= ConfigJuego.VELOCIDAD_SALTO_Y;
			x += ConfigJuego.AVANCE_SALTO_X;
			if (y <= ConfigJuego.Y_TECHO_SALTO) {
				subiendo = false;
			}
		} else if (!retrocediendo) {
			y += ConfigJuego.VELOCIDAD_SALTO_Y;
			x += ConfigJuego.AVANCE_SALTO_X;
			if (y >= ConfigJuego.Y_SUELO_MONO) {
				y = ConfigJuego.Y_SUELO_MONO;
				retrocediendo = true;
			}
		}

		if (retrocediendo) {
			x -= ConfigJuego.RETROCESO_X;
			if (x <= ConfigJuego.X_INICIAL_MONO) {
				x = ConfigJuego.X_INICIAL_MONO;
				retrocediendo = false;
				saltando = false;
			}
		}
	}
}
