package juego;

import java.awt.Color;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego {
	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
	private Image fondo;

	// Variables y métodos propios de cada grupo
	private Sonido sonidos;
	private double fondoX1;
	private double fondoX2;
	private double anchoFondoEscalado;
	private int puntaje;
	private int cooldownDisparo;

	Mono mono;
	Obstaculo[] obstaculos;
	Arbol[] arboles;
	Enemigo[] enemigos;
	Fruta[] frutas;
	List<Proyectil> piedras;

	Juego() {
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, ConfigJuego.TITULO, ConfigJuego.ANCHO_VENTANA, ConfigJuego.ALTO_VENTANA);
		fondo = Herramientas.cargarImagen(ConfigJuego.RUTA_FONDO);

		// Inicializar lo que haga falta para el juego
		this.sonidos = new Sonido();
		configurarFondo();

		mono = new Mono(ConfigJuego.X_INICIAL_MONO, ConfigJuego.Y_SUELO_MONO);
		obstaculos = new Obstaculo[3];
		for (int i = 0; i < obstaculos.length; i++) {
			double aux = Math.random() * 200 + 100;
			obstaculos[i] = new Obstaculo(300 * i + aux, ConfigJuego.Y_OBSTACULO);
		}
		arboles = new Arbol[2];
		for (int i = 0; i < arboles.length; i++) {
			arboles[i] = new Arbol(100 + ConfigJuego.ANCHO_VENTANA * i, ConfigJuego.Y_ARBOL_SUPERIOR);
		}
		enemigos = new Enemigo[2];
		for (int i = 0; i < enemigos.length; i++) {
			enemigos[i] = new Enemigo(ConfigJuego.ANCHO_VENTANA + 350 * i, ConfigJuego.Y_ENEMIGO);
		}
		frutas = new Fruta[2];
		for (int i = 0; i < frutas.length; i++) {
			frutas[i] = new Fruta(650 + 400 * i, ConfigJuego.Y_FRUTA_BASE - i * 50);
		}
		piedras = new ArrayList<>();

		// Inicia el juego!
		this.entorno.iniciar();
	}

	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y por lo
	 * tanto es el método más importante de esta clase. Aquí se debe actualizar el
	 * estado interno del juego para simular el paso del tiempo (ver el enunciado
	 * del TP para mayor detalle).
	 */
	public void tick() {
		dibujarFondoScroll();

		if (mono == null || !mono.estaVivo()) {
			dibujarHud();
			entorno.escribirTexto("GAME OVER", 330, 300);
			return;
		}

		if (cooldownDisparo > 0) {
			cooldownDisparo--;
		}

		for (int i = 0; i < arboles.length; i++) {
			if (arboles[i] != null) {
				arboles[i].moverse();
				arboles[i].dibujar(entorno);
			}
		}

		if (mono != null) {
			boolean saltoIniciado = false;
			if (entorno.sePresiono(entorno.TECLA_ESPACIO) && mono.saltar()) {
				sonidos.reproducirSalto();
				saltoIniciado = true;
			}

			boolean estaPosado = false;
			if (!saltoIniciado) {
				for (int i = 0; i < arboles.length; i++) {
					if (posado(mono, arboles[i]) && !mono.isSubiendo()) {
						estaPosado = true;
						break;
					}
				}
			}
			mono.setCongelado(estaPosado);

			mono.mover();
			mono.dibujar(entorno);

			if (cooldownDisparo == 0 && entorno.sePresiono('f')) {
				piedras.add(new Proyectil(mono.getX() + 35, mono.getY() - 10));
				sonidos.reproducirLanzar();
				cooldownDisparo = 15;
			}
		}

		for (int i = 0; i < obstaculos.length; i++) {
			if (obstaculos[i] != null) {
				obstaculos[i].moverse();
				obstaculos[i].dibujar(entorno);
				if (distanciaCorta(mono.getX(), mono.getY(), obstaculos[i].getX(), obstaculos[i].getY(), 45)) {
					mono.recibirDanio(1);
					sonidos.reproducirGolpe();
				}
			}
		}

		for (int i = 0; i < enemigos.length; i++) {
			if (enemigos[i] != null) {
				enemigos[i].moverse();
				enemigos[i].dibujar(entorno);
				if (enemigos[i].isActivo()
						&& distanciaCorta(mono.getX(), mono.getY(), enemigos[i].getX(), enemigos[i].getY(), 45)) {
					mono.recibirDanio(1);
					sonidos.reproducirGolpe();
				}
			}
		}

		for (int i = 0; i < frutas.length; i++) {
			if (frutas[i] != null) {
				frutas[i].moverse();
				frutas[i].dibujar(entorno);
				if (frutas[i].isActiva()
						&& distanciaCorta(mono.getX(), mono.getY(), frutas[i].getX(), frutas[i].getY(), 28)) {
					frutas[i].recolectar();
					puntaje += ConfigJuego.PUNTOS_FRUTA;
					mono.curar(1);
					sonidos.reproducirFruta();
				}
			}
		}

		actualizarPiedras();
		dibujarHud();
	}

	private void configurarFondo() {
		int anchoOriginal = (fondo != null) ? fondo.getWidth(null) : -1;
		anchoFondoEscalado = (anchoOriginal > 0)
				? anchoOriginal * ConfigJuego.ESCALA_FONDO
				: ConfigJuego.ANCHO_VENTANA;
		fondoX1 = anchoFondoEscalado / 2.0;
		fondoX2 = fondoX1 + anchoFondoEscalado;
	}

	private void dibujarFondoScroll() {
		entorno.dibujarRectangulo(400, 600, 800, 300, 0, Color.green);
		fondoX1 -= ConfigJuego.VELOCIDAD_FONDO;
		fondoX2 -= ConfigJuego.VELOCIDAD_FONDO;

		if (fondoX1 + anchoFondoEscalado / 2.0 <= 0) {
			fondoX1 = fondoX2 + anchoFondoEscalado;
		}
		if (fondoX2 + anchoFondoEscalado / 2.0 <= 0) {
			fondoX2 = fondoX1 + anchoFondoEscalado;
		}

		if (fondo != null && fondo.getWidth(null) > 0) {
			entorno.dibujarImagen(fondo, fondoX1, ConfigJuego.ALTO_VENTANA / 2.0, 0, ConfigJuego.ESCALA_FONDO);
			entorno.dibujarImagen(fondo, fondoX2, ConfigJuego.ALTO_VENTANA / 2.0, 0, ConfigJuego.ESCALA_FONDO);
		}
	}

	private void actualizarPiedras() {
		Iterator<Proyectil> it = piedras.iterator();
		while (it.hasNext()) {
			Proyectil piedra = it.next();
			piedra.moverse();
			piedra.dibujar(entorno);

			for (int i = 0; i < enemigos.length; i++) {
				Enemigo enemigo = enemigos[i];
				if (enemigo != null && enemigo.isActivo() && piedra.isActiva()
						&& distanciaCorta(piedra.getX(), piedra.getY(), enemigo.getX(), enemigo.getY(), 40)) {
					enemigo.destruir();
					piedra.desactivar();
					puntaje += ConfigJuego.PUNTOS_ENEMIGO;
					sonidos.reproducirGolpe();
					break;
				}
			}

			if (!piedra.isActiva()) {
				it.remove();
			}
		}
	}

	private void dibujarHud() {
		entorno.cambiarFont("SansSerif", 20, Color.WHITE);
		entorno.escribirTexto("Vidas: " + (mono != null ? mono.getVidas() : 0), 25, 35);
		entorno.escribirTexto("Puntos: " + puntaje, 25, 65);
	}

	public boolean posado(Mono m, Arbol a) {
		if (m == null || a == null) {
			return false;
		}
		return m.getX() < a.getX() + 100 && m.getX() > a.getX() - 100
				&& m.getY() < a.getY() - 30 && m.getY() > a.getY() - 40;
	}

	private boolean distanciaCorta(double x1, double y1, double x2, double y2, double umbral) {
		double dx = x1 - x2;
		double dy = y1 - y2;
		return (dx * dx + dy * dy) <= (umbral * umbral);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Juego juego = new Juego();
	}
}
