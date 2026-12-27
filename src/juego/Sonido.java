package juego;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sonido {
    private long ultimoGolpeMs;

    public void reproducirSalto() {
        reproducirWav("resources/sonidos/salto.wav");
    }

    public void reproducirLanzar() {
        reproducirWav("resources/sonidos/lanzar.wav");
    }

    public void reproducirFruta() {
        reproducirWav("resources/sonidos/fruta.wav");
    }

    public void reproducirGolpe() {
        long ahora = System.currentTimeMillis();
        if (ahora - ultimoGolpeMs < 300) {
            return;
        }
        ultimoGolpeMs = ahora;
        reproducirWav("resources/sonidos/golpe.wav");
    }

    private void reproducirWav(String ruta) {
        try {
            File archivo = new File(ruta);
            if (!archivo.exists()) {
                return;
            }
            try (AudioInputStream audio = AudioSystem.getAudioInputStream(archivo)) {
                Clip clip = AudioSystem.getClip();
                clip.open(audio);
                clip.start();
            }
        } catch (Exception ignored) {
            // Evita cortar el loop si falta un audio o el sistema no soporta el formato.
        }
    }
}
