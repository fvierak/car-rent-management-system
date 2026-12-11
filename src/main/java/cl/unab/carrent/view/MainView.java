package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import javax.swing.border.EmptyBorder;

import cl.unab.carrent.audio.MusicPlayer;
import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.Vehiculo;
import cl.unab.carrent.repository.CsvRepository;
import cl.unab.carrent.view.components.LogoPanel;

public class MainView extends JFrame {

    private final MusicPlayer musica = new MusicPlayer();
    private final LogoPanel logo = new LogoPanel();
    private final ArrayList<Cliente> clientes;
    private final ArrayList<Vehiculo> vehiculos;
    private final ArrayList<ArriendoCuota> arriendos;
    private final CsvRepository repository;

    private static final float VOLUMEN_INICIAL = 0.5f;
    private static final float FACTOR_DUCKING = 0.25f;
    private static final String MUSICA_MENU = "/audio/a_synthetic_device.wav";

    public MainView(ArrayList<Cliente> clientes, ArrayList<Vehiculo> vehiculos,
            ArrayList<ArriendoCuota> arriendos, CsvRepository repository) {
        super("Car Rent");
        this.clientes = clientes;
        this.vehiculos = vehiculos;
        this.arriendos = arriendos;
        this.repository = repository;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(logo, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 10));
        menu.setBorder(new EmptyBorder(15, 20, 15, 20));

        JButton btnCliente = new JButton("Nuevo Cliente");
        JButton btnArriendoCuota = new JButton("Nuevo Arriendo con Cuota");
        JButton btnPagarCuota = new JButton("Pagar Cuota");
        menu.add(btnCliente);
        menu.add(btnArriendoCuota);
        menu.add(btnPagarCuota);
        add(menu, BorderLayout.CENTER);

        // La barra conserva los botones originales y agrega los accesos solicitados.
        JMenuBar barraMenu = new JMenuBar();
        JMenu menuArriendos = new JMenu("Arriendos");
        JMenuItem itemArrendar = new JMenuItem("Arrendar con cuotas");
        JMenuItem itemPagar = new JMenuItem("Pagar cuotas");
        menuArriendos.add(itemArrendar);
        menuArriendos.add(itemPagar);
        barraMenu.add(menuArriendos);
        setJMenuBar(barraMenu);

        JPanel panelAudio = new JPanel(new FlowLayout());
        JToggleButton btnMute = new JToggleButton("Silenciar");
        JSlider sliderVolumen = new JSlider(0, 100, Math.round(VOLUMEN_INICIAL * 100));
        JLabel lblVolumen = new JLabel(sliderVolumen.getValue() + "%");
        panelAudio.add(btnMute);
        panelAudio.add(sliderVolumen);
        panelAudio.add(lblVolumen);
        add(panelAudio, BorderLayout.SOUTH);

        btnCliente.addActionListener(e -> abrirCliente());
        btnArriendoCuota.addActionListener(e -> abrirArriendo());
        btnPagarCuota.addActionListener(e -> abrirPagos());
        itemArrendar.addActionListener(e -> abrirArriendo());
        itemPagar.addActionListener(e -> abrirPagos());

        btnMute.addActionListener(e -> {
            musica.setMute(btnMute.isSelected());
            btnMute.setText(btnMute.isSelected() ? "Activar sonido" : "Silenciar");
        });

        sliderVolumen.addChangeListener(e -> {
            musica.setVolumen(sliderVolumen.getValue() / 100.0f);
            lblVolumen.setText(sliderVolumen.getValue() + "%");
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                musica.detener();
                logo.detener();
            }
        });

        pack();
        setLocationRelativeTo(null);
        logo.iniciar();
        musica.setVolumen(VOLUMEN_INICIAL);
        musica.reproducir(MUSICA_MENU);
    }

    private void abrirCliente() {
        abrirVentana(new ClienteView(this, clientes, repository));
    }

    private void abrirArriendo() {
        abrirVentana(new ArriendoConCuotaView(
                this, clientes, vehiculos, arriendos, repository));
    }

    private void abrirPagos() {
        abrirVentana(new PagarCuotaView(this, clientes, arriendos, repository));
    }

    private void abrirVentana(JDialog ventana) {
        float volumenAnterior = musica.getVolumen();
        musica.setVolumen(volumenAnterior * FACTOR_DUCKING);
        logo.detener();
        try {
            ventana.setVisible(true);
        } finally {
            musica.setVolumen(volumenAnterior);
            logo.iniciar();
        }
    }
}
