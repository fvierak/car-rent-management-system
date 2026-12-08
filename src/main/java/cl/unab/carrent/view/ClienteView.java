package cl.unab.carrent.view;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ClienteView extends JDialog{

    public ClienteView(JFrame parent) {

        // Config de la ventana
        super(parent, "Cliente", true);
        setSize(400, 400);
        setLocationRelativeTo(parent);

        // Panel que contendrá los componentes
        JPanel panel = new JPanel();

        // Márgenes internos del panel
        panel.setBorder(new EmptyBorder(20,30,20,30));

        // Se organizan los componentes en 4 filas (una para cada elemento)
        panel.setLayout(new GridLayout(0,1,10,10));

        // Elementos de la interfaz
        JLabel titulo = new JLabel("Cliente");

        JTextField cedula = new JTextField();
        JTextField nombre = new JTextField();
        JComboBox<String> vigente = new JComboBox<>(new String[] {"true", "false"});
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        panel.add(titulo);
        panel.add(new JLabel("Cédula"));
        panel.add(cedula);
        panel.add(new JLabel("Nombre"));
        panel.add(nombre);
        panel.add(new JLabel("¿Vigente?"));
        panel.add(vigente);
        panel.add(btnGuardar);
        panel.add(btnCancelar);
        
        add(panel);

        // Agregar actionlisteners a continuación
    }
}
