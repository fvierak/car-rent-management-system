package cl.unab.carrent.view;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
// import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
// import javax.swing.SwingConstants;
// import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import cl.unab.carrent.audio.MusicPlayer;
import cl.unab.carrent.view.components.LogoPanel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainView extends JFrame{

    private final MusicPlayer musica = new MusicPlayer();
    private final LogoPanel logo = new LogoPanel();

    private static final float VOLUMEN_INICIAL = 0.5f;
    private static final float FACTOR_DUCKING = 0.25f;
    // private static final int DURACION_FADE_IN = 2000;

    private static final String MUSICA_MENU =
            "/audio/a_synthetic_device.wav";


    public MainView() {

        super("Car Rent");

        // Config de la ventana
        // setTitle("Car-Rent");
        // setSize(400,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel animado superior
        add(logo, BorderLayout.NORTH);

        // Panel que contendrá los botones
        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 10));

        // Márgenes internos del panel
        menu.setBorder(new EmptyBorder(15, 20, 15, 20));

        // Se organizan los componentes en 4 filas (una para cada elemento)
        // menu.setLayout(new GridLayout(4,1,10,10));

        // Creación de botones

        // Panel de controles de audio
        JPanel panelAudio = new JPanel(new FlowLayout());

        // Botón para silenciar y activar sonido
        JToggleButton btnMute = new JToggleButton("Silenciar");

        // Slider de volumen
        JSlider sliderVolumen = new JSlider(
            0,
            100,
            Math.round(VOLUMEN_INICIAL * 100)
        );

        // Etiqueta con el volumen actual
        JLabel lblVolumen = new JLabel(
            sliderVolumen.getValue() + "%"
        );

        // JLabel titulo = new JLabel("Menú principal", SwingConstants.CENTER);

        JButton btnCliente = new JButton("Nuevo Cliente");
        JButton btnArriendoCuota = new JButton("Nuevo Arriendo con Cuota");
        JButton btnPagarCuota = new JButton("Pagar Cuota");

        // Agregamos los botones al panel
        // menu.add(titulo);
        menu.add(btnCliente);
        menu.add(btnArriendoCuota);
        menu.add(btnPagarCuota);

        // Incorporamos el menu a la ventana
        add(menu, BorderLayout.CENTER);

        // Incorporar componentes de audio al panel
        panelAudio.add(btnMute);
        panelAudio.add(sliderVolumen);
        panelAudio.add(lblVolumen);

        // Incorporar panel a la ventana
        add(panelAudio, BorderLayout.SOUTH);

        // Configuramos los eventos
        btnCliente.addActionListener(e -> {
            
            abrirVentana(new ClienteView(this));
        });

        btnArriendoCuota.addActionListener(e -> {

            abrirVentana(new ArriendoConCuotaView(this));
        });

        btnPagarCuota.addActionListener(e -> {

            // TODO: IMPLEMENTAR
            // abrirVentana(new PagarCuotaView(this));
        });

        // Liberar recursos al cerrar la aplicación
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                musica.detener();
                logo.detener();
            }
        });

        // Configuración del evento de silencio
        btnMute.addActionListener(e -> {

            musica.setMute(btnMute.isSelected());

            if (btnMute.isSelected()) {
                btnMute.setText("Activar sonido");
            } else {
                btnMute.setText("Silenciar");
            }
        });

        // Configuración del evento de volumen
        sliderVolumen.addChangeListener(e -> {

            float volumen = sliderVolumen.getValue() / 100.0f;

            musica.setVolumen(volumen);

            lblVolumen.setText(sliderVolumen.getValue() + "%");
        });

        // Ajustar tamaño y centrar ventana
        pack();
        setLocationRelativeTo(null);        

        // Iniciar animación
        logo.iniciar();

        // Iniciar música sin volumen
        musica.setVolumen(VOLUMEN_INICIAL); // NOTA: por ahora iniciaré con 50% de volumen, pero si quisiera iniciar sin volumen, hay que reemplazar por 0.0f
        musica.reproducir(MUSICA_MENU);
        
        // musica.reproducir(MUSICA_MENU);

        // Aumentar progresivamente el volumen
        // musica.fadeIn(VOLUMEN_INICIAL, DURACION_FADE_IN); // NOTA: Por ahora, no usaré fade in.
    }

    /**
     * Abre un diálogo modal, reduce temporalmente el volumen
     * de la música y detiene la animación del menú.
     */
    private void abrirVentana(JDialog ventana) {

        // Guardar el volumen configurado por el usuario
        float volumenAnterior = musica.getVolumen();

        // Aplicar audio ducking
        musica.setVolumen(volumenAnterior * FACTOR_DUCKING);

        // Detener la animación
        logo.detener();

        try {
            ventana.setVisible(true);

        } finally {

            // Restaurar el volumen anterior
            musica.setVolumen(volumenAnterior);

            // Reanudar la animación
            logo.iniciar();
        }
    }
}
