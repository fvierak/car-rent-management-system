package cl.unab.carrent.view.components;

import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class LogoPanel extends JPanel {

    private double tiempo = 0;
    private final Timer timer;

    private final int[] estrellasX = new int[100];
    private final int[] estrellasY = new int[100];

    public LogoPanel() {

        setPreferredSize(new Dimension(400, 180));
        setBackground(Color.BLACK);

        Random random = new Random();

        // Generar posiciones iniciales de las estrellas
        for (int i = 0; i < estrellasX.length; i++) {
            estrellasX[i] = random.nextInt(400);
            estrellasY[i] = random.nextInt(180);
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

        // Dibujar estrellas
        g2.setColor(Color.WHITE);

        for (int i = 0; i < estrellasX.length; i++) {

            int x = Math.floorMod(
                estrellasX[i] - (int)(tiempo * 30),
                getWidth()
            );

            int y = estrellasY[i] % getHeight();

            g2.fillRect(x, y, 2, 2);
        }

        // Configuración del logo
        g2.setFont(new Font("Monospaced", Font.BOLD, 40));
        g2.setColor(Color.GREEN);

        String logo = "CAR RENT";

        FontMetrics fm = g2.getFontMetrics();

        int x = (getWidth() - fm.stringWidth(logo)) / 2;

        // Movimiento sinusoidal
        int y = getHeight() / 2
                + (int)(Math.sin(tiempo) * 15);

        g2.drawString(logo, x, y);

        g2.dispose();
    }
}