package cl.unab.carrent.view.components;

import java.awt.*;
import java.awt.font.GlyphVector;
import java.util.Random;
import javax.swing.*;

public class LogoPanel extends JPanel {

    private double tiempo = 0;
    private final Timer timer;

    private final int[] estrellasX = new int[100];
    private final int[] estrellasY = new int[100];
    private final int[] estrellasNivel = new int[100];

    private static final String LOGO = "CAR RENT";

    private static final String SUBTITULO =
            "VEHICLE MANAGEMENT SYSTEM";

    private static final String SCROLLER =
            "+++ AUTOR: FELIPE VIERA KLEIN   ///   "
            + "UNIVERSIDAD ANDRÉS BELLO   ///   "
            + "PROFESOR: GONZALO EDUARDO PERÉZ CORREA   ///   "
            + "12/12/2026   +++     ";

    // Paleta de colores CRT
    private static final Color VERDE_CRT =
            new Color(57, 255, 112);

    private static final Color VERDE_OSCURO =
            new Color(34, 120, 60);

    private static final Color VERDE_GLOW =
            new Color(0, 255, 85, 18);

    private static final Color FONDO_BARRA =
            new Color(3, 16, 8);

    public LogoPanel() {

        setPreferredSize(new Dimension(500, 220));
        setBackground(Color.BLACK);

        Random random = new Random();

        // Generar posiciones y niveles de profundidad
        for (int i = 0; i < estrellasX.length; i++) {

            estrellasX[i] = random.nextInt(500);
            estrellasY[i] = random.nextInt(220);

            // Tres niveles de profundidad: 0, 1 y 2
            estrellasNivel[i] = random.nextInt(3);
        }

        // Actualizar la animación cada 16 ms
        timer = new Timer(16, e -> {
            tiempo += 0.04;
            repaint();
        });
    }

    public void iniciar() {
        timer.start();
    }

    public void detener() {
        timer.stop();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setRenderingHint(
            RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        );

        // Evitar divisiones por cero
        if (getWidth() > 0 && getHeight() > 0) {

            dibujarEstrellas(g2);
            dibujarLogo(g2);
            dibujarSubtitulo(g2);
            dibujarScroller(g2);

            // Aplicar efecto CRT sobre toda la animación
            dibujarScanlines(g2);
        }

        g2.dispose();
    }

    /**
     * Dibuja estrellas con tres niveles de profundidad.
     */
    private void dibujarEstrellas(Graphics2D g2) {

        for (int i = 0; i < estrellasX.length; i++) {

            int nivel = estrellasNivel[i];

            int velocidad;
            int tamano;

            switch (nivel) {

                case 0:
                    velocidad = 15;
                    tamano = 1;
                    g2.setColor(new Color(22, 68, 38));
                    break;

                case 1:
                    velocidad = 30;
                    tamano = 2;
                    g2.setColor(new Color(50, 137, 74));
                    break;

                default:
                    velocidad = 55;
                    tamano = 3;
                    g2.setColor(new Color(156, 239, 177));
                    break;
            }

            int x = Math.floorMod(
                estrellasX[i] - (int)(tiempo * velocidad),
                getWidth()
            );

            int y = estrellasY[i] % getHeight();

            g2.fillRect(x, y, tamano, tamano);
        }
    }

    /**
     * Dibuja el logo con movimiento sinusoidal
     * y resplandor verde estilo CRT.
     */
    private void dibujarLogo(Graphics2D g2) {

        Font fuente = new Font(
            "Monospaced", Font.BOLD, 56
        );

        g2.setFont(fuente);

        FontMetrics fm = g2.getFontMetrics();

        // Centrar horizontalmente
        int x = (getWidth() - fm.stringWidth(LOGO)) / 2;

        // Movimiento sinusoidal vertical
        int y = getHeight() / 2
                + (int)(Math.sin(tiempo) * 11);

        // Convertir el texto en una figura geométrica
        GlyphVector glyph = fuente.createGlyphVector(
            g2.getFontRenderContext(), LOGO
        );

        Shape figuraLogo = glyph.getOutline(x, y);

        // Resplandor verde mediante contornos superpuestos
        for (int i = 12; i >= 2; i -= 2) {

            g2.setStroke(new BasicStroke(
                i,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            g2.setColor(VERDE_GLOW);
            g2.draw(figuraLogo);
        }

        // Rellenar el logo con verde CRT
        g2.setColor(VERDE_CRT);
        g2.fill(figuraLogo);
    }

    /**
     * Dibuja el subtítulo debajo del logo.
     */
    private void dibujarSubtitulo(Graphics2D g2) {

        g2.setFont(new Font(
            "Monospaced", Font.BOLD, 12
        ));

        g2.setColor(VERDE_CRT);

        FontMetrics fm = g2.getFontMetrics();

        int x = (getWidth()
                - fm.stringWidth(SUBTITULO)) / 2;

        int y = getHeight() / 2 + 34;

        g2.drawString(SUBTITULO, x, y);
    }

    /**
     * Dibuja los créditos académicos desplazándose
     * continuamente en la parte inferior.
     */
    private void dibujarScroller(Graphics2D g2) {

        int alturaBarra = 38;
        int posicionY = getHeight() - alturaBarra;

        // Fondo de la barra inferior
        g2.setColor(FONDO_BARRA);

        g2.fillRect(
            0,
            posicionY,
            getWidth(),
            alturaBarra
        );

        // Línea superior de la barra
        g2.setColor(VERDE_OSCURO);
        g2.fillRect(0, posicionY, getWidth(), 1);

        // Configuración del texto
        g2.setFont(new Font(
            "Monospaced", Font.BOLD, 14
        ));

        g2.setColor(VERDE_CRT);

        FontMetrics fm = g2.getFontMetrics();

        int anchoTexto = fm.stringWidth(SCROLLER);

        // Desplazamiento horizontal continuo
        int desplazamiento = Math.floorMod(
            (int)(tiempo * 35),
            anchoTexto
        );

        int y = posicionY
                + (alturaBarra - fm.getHeight()) / 2
                + fm.getAscent();

        // Repetir el texto para crear un bucle continuo
        for (int x = -desplazamiento;
                x < getWidth();
                x += anchoTexto) {

            g2.drawString(SCROLLER, x, y);
        }
    }

    /**
     * Simula las líneas de barrido de un monitor CRT.
     */
    private void dibujarScanlines(Graphics2D g2) {

        g2.setColor(new Color(0, 0, 0, 45));

        for (int y = 0; y < getHeight(); y += 3) {

            g2.fillRect(0, y, getWidth(), 1);
        }
    }
}