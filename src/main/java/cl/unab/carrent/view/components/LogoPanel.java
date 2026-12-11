package cl.unab.carrent.view.components;

import java.awt.*;
import java.awt.font.GlyphVector;
import java.awt.geom.Path2D;
import java.util.Random;
import javax.swing.*;

public class LogoPanel extends JPanel {

    private static final int ANCHO = 500;
    private static final int ALTO = 220;
    private static final int HORIZONTE = 101;
    private static final int INICIO_BARRA = 192;
    private static final String LOGO = "CAR RENT";
    private static final String SUBTITULO = "VEHICLE MANAGEMENT SYSTEM";
    private static final String SCROLLER =
            "+++ AUTOR: FELIPE VIERA KLEIN   ///   "
            + "UNIVERSIDAD ANDRÉS BELLO   ///   "
            + "PROFESOR: GONZALO EDUARDO PERÉZ CORREA   ///   "
            + "12/12/2026   +++     ";

    private static final Color VERDE_CRT = new Color(57, 255, 112);
    private static final Color VERDE_CLARO = new Color(145, 255, 178);
    private static final Color VERDE_OSCURO = new Color(34, 120, 60);
    private static final Color VERDE_REJILLA = new Color(20, 61, 36);
    private static final Color VERDE_GLOW = new Color(0, 255, 85, 22);
    private static final Color FONDO_CARROCERIA = new Color(5, 24, 13);
    private static final Color FONDO_BARRA = new Color(3, 16, 8);
    private static final Color SCANLINE = new Color(0, 0, 0, 45);

    private static final Font FUENTE_LOGO = new Font("Monospaced", Font.BOLD, 50);
    private static final Font FUENTE_SUBTITULO = new Font("Monospaced", Font.BOLD, 12);
    private static final Font FUENTE_CREDITOS = new Font("Monospaced", Font.BOLD, 13);

    // Perfiles de la escena en el lienzo virtual de 500 × 220.
    private static final Shape SIERRAS = trazado(0, 101, 52, 84, 76, 92, 113, 76,
            144, 92, 170, 88, 205, 101, 294, 101, 332, 84, 354, 91, 389, 76,
            433, 95, 452, 88, 500, 101);
    private static final Shape ASFALTO = trazado(234, 101, 266, 101, 459, 192, 41, 192);
    private static final Shape CARROCERIA = trazado(-86, 40, -78, 23, -58, 16,
            -40, 0, 40, 0, 58, 16, 78, 23, 86, 40, 82, 57, 66, 64, -66, 64, -82, 57);
    private static final Shape LUNETA = trazado(-36, 5, 36, 5, 50, 17, -50, 17);

    private final int[] estrellasX = new int[45];
    private final int[] estrellasY = new int[45];
    private final Timer timer;
    private double tiempo;
    private Shape contornoLogo;

    public LogoPanel() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(Color.BLACK);

        Random random = new Random(17);
        for (int i = 0; i < estrellasX.length; i++) {
            estrellasX[i] = random.nextInt(ANCHO);
            estrellasY[i] = random.nextInt(HORIZONTE - 5);
        }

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
        double escala = Math.min(getWidth() / (double) ANCHO, getHeight() / (double) ALTO);
        if (escala <= 0) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.translate((getWidth() - ANCHO * escala) / 2, (getHeight() - ALTO * escala) / 2);
            g2.scale(escala, escala);
            g2.clipRect(0, 0, ANCHO, ALTO);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            dibujarFondo(g2);
            dibujarCarretera(g2);
            dibujarAutomovil(g2);
            dibujarLogo(g2);
            dibujarSubtitulo(g2);
            dibujarScroller(g2);
            dibujarScanlines(g2);
        } finally {
            g2.dispose();
        }
    }

    private void dibujarFondo(Graphics2D g2) {
        for (int i = 0; i < estrellasX.length; i++) {
            g2.setColor(i % 5 == 0 ? VERDE_OSCURO : VERDE_REJILLA);
            int tamano = i % 5 == 0 ? 2 : 1;
            g2.fillRect(estrellasX[i], estrellasY[i], tamano, tamano);
        }
        g2.setColor(FONDO_BARRA);
        g2.fill(SIERRAS);
        g2.setColor(VERDE_REJILLA);
        g2.draw(SIERRAS);
        g2.drawLine(0, HORIZONTE, ANCHO, HORIZONTE);
    }

    private void dibujarCarretera(Graphics2D g2) {
        g2.setColor(FONDO_BARRA);
        g2.fill(ASFALTO);
        g2.setColor(VERDE_REJILLA);
        for (int x = -100; x <= 600; x += 50) {
            g2.drawLine(250, HORIZONTE, x, INICIO_BARRA);
        }
        g2.setColor(VERDE_OSCURO);
        g2.draw(ASFALTO);

        // La proyección cuadrática separa y acelera las marcas hacia el primer plano.
        double fase = (tiempo * 0.55) % 1.0;
        for (int i = 0; i < 9; i++) {
            double profundidad = (i + fase) / 9;
            int y = HORIZONTE + (int) (profundidad * profundidad * (INICIO_BARRA - HORIZONTE));
            int semiancho = 16 + (int) ((y - HORIZONTE) * 193.0 / (INICIO_BARRA - HORIZONTE));
            g2.setColor(VERDE_REJILLA);
            g2.drawLine(0, y, 250 - semiancho, y);
            g2.drawLine(250 + semiancho, y, ANCHO, y);
            g2.setColor(VERDE_OSCURO);
            int anchoMarca = 1 + (int) (4 * profundidad);
            g2.fillRect(250 - anchoMarca, y, 2 * anchoMarca, 1 + (int) (6 * profundidad));
        }
    }

    private void dibujarAutomovil(Graphics2D g2) {
        Graphics2D auto = (Graphics2D) g2.create();
        try {
            auto.translate(250 + 2 * Math.sin(tiempo), 113 + 1.5 * Math.sin(tiempo * 2.3));
            auto.setColor(FONDO_CARROCERIA);
            auto.fillOval(-95, 56, 190, 15);
            auto.setColor(VERDE_OSCURO);
            auto.fillRoundRect(-75, 49, 25, 19, 7, 7);
            auto.fillRoundRect(50, 49, 25, 19, 7, 7);
            auto.setColor(FONDO_CARROCERIA);
            auto.fill(CARROCERIA);
            auto.setColor(VERDE_GLOW);
            auto.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            auto.draw(CARROCERIA);
            auto.setColor(VERDE_CRT);
            auto.setStroke(new BasicStroke(1.6f));
            auto.draw(CARROCERIA);

            auto.setColor(VERDE_OSCURO);
            auto.draw(LUNETA);
            auto.drawLine(-58, 16, -76, 25);
            auto.drawLine(58, 16, 76, 25);
            auto.drawLine(-72, 26, 72, 26);
            auto.drawLine(-79, 51, 79, 51);

            auto.setColor(VERDE_CLARO);
            auto.drawRoundRect(-73, 32, 38, 10, 3, 3);
            auto.drawRoundRect(35, 32, 38, 10, 3, 3);
            for (int x = 41; x <= 65; x += 8) {
                auto.drawLine(x, 35, x, 39);
                auto.drawLine(-x, 35, -x, 39);
            }
            auto.setColor(VERDE_OSCURO);
            auto.drawRect(-16, 34, 32, 10);
            auto.drawLine(-10, 39, 10, 39);
            auto.drawLine(-56, 58, 56, 58);
        } finally {
            auto.dispose();
        }
    }

    private void dibujarLogo(Graphics2D g2) {
        Graphics2D letras = (Graphics2D) g2.create();
        try {
            if (contornoLogo == null) {
                GlyphVector glifos = FUENTE_LOGO.createGlyphVector(letras.getFontRenderContext(), LOGO);
                contornoLogo = glifos.getOutline();
            }
            letras.translate(ANCHO / 2.0 - contornoLogo.getBounds2D().getCenterX(),
                    57 + 3 * Math.sin(tiempo));
            letras.setColor(VERDE_GLOW);
            for (int ancho = 12; ancho >= 2; ancho -= 2) {
                letras.setStroke(new BasicStroke(ancho, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                letras.draw(contornoLogo);
            }
            letras.setColor(VERDE_CRT);
            letras.fill(contornoLogo);
        } finally {
            letras.dispose();
        }
    }

    private void dibujarSubtitulo(Graphics2D g2) {
        g2.setFont(FUENTE_SUBTITULO);
        g2.setColor(VERDE_CRT);
        int x = (ANCHO - g2.getFontMetrics().stringWidth(SUBTITULO)) / 2;
        g2.drawString(SUBTITULO, x, 79);
    }

    private void dibujarScroller(Graphics2D g2) {
        g2.setColor(FONDO_BARRA);
        g2.fillRect(0, INICIO_BARRA, ANCHO, ALTO - INICIO_BARRA);
        g2.setColor(VERDE_OSCURO);
        g2.drawLine(0, INICIO_BARRA, ANCHO, INICIO_BARRA);
        g2.setFont(FUENTE_CREDITOS);
        g2.setColor(VERDE_CRT);
        int anchoTexto = g2.getFontMetrics().stringWidth(SCROLLER);
        int desplazamiento = (int) ((tiempo * 35) % anchoTexto);
        for (int x = -desplazamiento; x < ANCHO; x += anchoTexto) {
            g2.drawString(SCROLLER, x, 210);
        }
    }

    private void dibujarScanlines(Graphics2D g2) {
        g2.setColor(SCANLINE);
        for (int y = 0; y < ALTO; y += 3) {
            g2.fillRect(0, y, ANCHO, 1);
        }
    }

    private static Shape trazado(int... puntos) {
        Path2D camino = new Path2D.Double();
        camino.moveTo(puntos[0], puntos[1]);
        for (int i = 2; i < puntos.length; i += 2) {
            camino.lineTo(puntos[i], puntos[i + 1]);
        }
        camino.closePath();
        return camino;
    }
}
