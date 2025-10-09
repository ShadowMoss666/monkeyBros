package juego;

import java.awt.Color;
import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego {
	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
	private Image fondo;

	// Variables y métodos propios de cada grupo
	// ...
	Mono mono;
	Obstaculo[] obstaculos;
	Arbol[] arboles;

	Juego() {
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Selva Mono Capuchino - Grupo 10 - v1", 800, 600);
		fondo = Herramientas.cargarImagen("resources/jungleBackground.png");
		// Inicializar lo que haga falta para el juego
		// ...
		mono = new Mono(100, 394);
		obstaculos = new Obstaculo[3];
		for (int i = 0; i < obstaculos.length; i++) {
			double aux = Math.random() * 200 + 100;
			obstaculos[i] = new Obstaculo(300 * i + aux, 440);
		}
		arboles = new Arbol[2];
		for (int i = 0; i < arboles.length; i++) {
			arboles[i] = new Arbol(100 + 800 * i, 280);
		}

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
		entorno.dibujarRectangulo(400, 600, 800, 300, 0, Color.green);
		entorno.dibujarImagen(fondo, 400, 300, 0, 2.35);
		for (int i = 0; i < arboles.length; i++) {
			if (arboles[i] != null) {
				arboles[i].moverse();
				arboles[i].dibujar(entorno);
			}
		}
		if (mono != null) {
			mono.dibujar(entorno);
			mono.mover();
			if (entorno.sePresiono(entorno.TECLA_ESPACIO)) {
				mono.saltar();
			}
		}
		for (int i = 0; i < obstaculos.length; i++) {
			if (obstaculos[i] != null) {
				obstaculos[i].moverse();
				obstaculos[i].dibujar(entorno);
			}
		}
		for (int i = 0; i < arboles.length; i++) {
			if (posado(mono, arboles[i]) && !mono.subiendo) {
				mono.congelado = true;
				break;
			} else {
				mono.congelado = false;
			}
		}
	}

	public boolean posado(Mono m, Arbol a) {
		return m.x < a.x + 100 && m.x > a.x - 100 && m.y < a.y - 30 && m.y > a.y - 40;
	}

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Juego juego = new Juego();
	}
}
