package cl.unab.carrent.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import java.awt.BorderLayout;
import java.awt.GridLayout;

public class MainView extends JFrame{


    public MainView() {

        // TODO: Poner un video en ASCII con música como los emuladores antiguos.
        
        // Config de la ventana
        setTitle("Car-Rent");
        setSize(400,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel que contendrá los componentes
        JPanel panel = new JPanel();

        // Márgenes internos del panel
        panel.setBorder(new EmptyBorder(20,30,20,30));

        // Se organizan los componentes en 4 filas (una para cada elemento)
        panel.setLayout(new GridLayout(4,1,10,10));

        // Creamos los elementos de la interfaz
        JLabel titulo = new JLabel("Menú principal", SwingConstants.CENTER);

        JButton btnCliente = new JButton("Nuevo Cliente");
        JButton btnArriendoCuota = new JButton("Nuevo Arriendo con Cuota");
        JButton btnPagarCuota = new JButton("Pagar Cuota");

        // Agregamos los elementos al panel
        panel.add(titulo);
        panel.add(btnCliente);
        panel.add(btnArriendoCuota);
        panel.add(btnPagarCuota);

        // Incorporamos el panel a la ventana
        add(panel);

        // Configuramos cada botón
        btnCliente.addActionListener(e -> {
            
            ClienteView clienteView = new ClienteView(this);
            clienteView.setVisible(true);
        });

        btnArriendoCuota.addActionListener(e -> {

            ArriendoConCuotaView arriendoConCuotaView = new ArriendoConCuotaView(this);
            arriendoConCuotaView.setVisible(true); 
        });

        btnPagarCuota.addActionListener(e -> {

            
        });
    }
}
