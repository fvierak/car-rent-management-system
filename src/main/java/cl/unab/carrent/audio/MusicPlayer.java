package cl.unab.carrent.audio;

import javax.sound.sampled.*;
import java.net.URL;

public class MusicPlayer {

    private Clip clip;

    // Volumen inicial completo
    private float volumen = 1.0f;

    private boolean muted = false;

    public void reproducir(String ruta) {

        detener();

        try {
            URL archivo = getClass().getResource(ruta);

            if (archivo == null) {
                throw new IllegalArgumentException(
                    "Archivo de audio no encontrado: " + ruta
                );
            }

            try (AudioInputStream audio =
                    AudioSystem.getAudioInputStream(archivo)) {

                clip = AudioSystem.getClip();
                clip.open(audio);

                // Aplicar configuración antes de reproducir
                aplicarVolumen();

                // Reproducción continua
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }

        } catch (Exception e) {
            detener();
            e.printStackTrace();
        }
    }

    public void detener() {

        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }

    public void pausar() {

        if (clip != null) {
            clip.stop();
        }
    }

    public void reanudar() {

        if (clip != null && !clip.isRunning()) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void fadeIn(float volumenObjetivo, int duracionMs) {

        int intervalo = 25;
        long inicio = System.nanoTime();

        setVolumen(0.0f);

        javax.swing.Timer timer = new javax.swing.Timer(
            intervalo, null
        );

        timer.addActionListener(e -> {

            double transcurrido =
                (System.nanoTime() - inicio) / 1_000_000.0;

            float progreso = (float) Math.min(
                1.0, transcurrido / duracionMs
            );

            setVolumen(volumenObjetivo * progreso);

            if (progreso >= 1.0f) {
                timer.stop();
            }
        });

        timer.start();
    }

    public void setVolumen(float volumen) {

        // Limitar el volumen entre 0 y 1
        this.volumen = Math.max(0.0f,
                Math.min(1.0f, volumen));

        aplicarVolumen();
    }

    public float getVolumen() {
        return volumen;
    }

    public void setMute(boolean muted) {

        this.muted = muted;
        aplicarVolumen();
    }

    public boolean isMuted() {
        return muted;
    }

    public void toggleMute() {
        setMute(!muted);
    }

    private void aplicarVolumen() {

        if (clip == null || !clip.isOpen()) {
            return;
        }

        boolean silencio = muted || volumen == 0.0f;

        // Control de volumen
        if (clip.isControlSupported(
                FloatControl.Type.MASTER_GAIN)) {

            FloatControl control = (FloatControl)
                    clip.getControl(
                        FloatControl.Type.MASTER_GAIN
                    );

            float decibelios;

            if (silencio) {
                decibelios = control.getMinimum();

            } else {
                decibelios = (float)
                        (20 * Math.log10(volumen));
            }

            // Respetar los límites del dispositivo
            decibelios = Math.max(
                control.getMinimum(),
                Math.min(control.getMaximum(), decibelios)
            );

            control.setValue(decibelios);
        }

        // Control de silencio, si está disponible
        if (clip.isControlSupported(
                BooleanControl.Type.MUTE)) {

            BooleanControl control = (BooleanControl)
                    clip.getControl(BooleanControl.Type.MUTE);

            control.setValue(silencio);
        }
    }
}