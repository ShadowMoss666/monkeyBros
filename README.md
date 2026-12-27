# monkeyBros en Java

Prototipo de juego side-scrolling en Java, con enfásis en programación orientada a objetos.

## Reglas del juego

- El jugador controla a un mono que avanza por la pantalla esquivando obstáculos y enemigos (saltando con `ESPACIO` o lanzando proyectiles con `F`).
- Al impactar enemigos o recolectar frutas se suman puntos; las frutas además recuperan vida (con tope en la vida inicial).
- El mono cuenta con vidas limitadas y un período corto de invulnerabilidad tras recibir daño; al llegar a 0 vidas pierde.
- El mono puede posarse temporalmente sobre las copas de los árboles.

## Aclaraciones

- Proyecto de cursada enfocado en POO; no se conserva el enunciado original ni el cierre formal de la entrega.
- No hay desplazamiento libre horizontal del jugador: la sensación de avance se logra mediante scroll infinito del fondo y reciclaje de árboles, obstáculos, enemigos y frutas de derecha a izquierda.
- Las entidades de renderizado incluyen respaldos visuales (`Color`/rectángulos) y manejo tolerante a fallos en audio para poder probar el prototipo sin todos los assets cargados.

## Lo que está hecho

- [x] Enemigos con movimiento, reciclaje y colisión con el mono.
- [x] Piedra arrojadiza (`Proyectil`) con cooldown de disparo y colisión contra enemigos.
- [x] Constantes centralizadas en `ConfigJuego` (eliminación de valores mágicos principales).
- [x] Sistema de vidas, invulnerabilidad temporal, curación y pantalla de `GAME OVER` en `Mono`/`Juego`.
- [x] Clase `Sonido` con cooldown anti-saturación para eventos de salto, lanzamiento, golpe y fruta.
- [x] Frutas con escala ajustada, recolección y puntaje.

## Lo que falta

- [ ] Implementar munición limitada.
- [ ] Incorporar los archivos `.png` y `.wav` definitivos en `resources/` y ajustar umbrales de colisión/altura del piso visual.
- [ ] Agregar opción para reiniciar la partida tras `GAME OVER` sin cerrar la ventana.
- [ ] Mejorar colisión entre piedra arrojada y enemigos.
- [ ] Agregar menú inicial para configurar resolución, sonidos y dificultad.
- [ ] Agregar la posibilidad de bajar de los árboles.
- [ ] Mejorar las apariciones de enemigos, frutas, árboles.
