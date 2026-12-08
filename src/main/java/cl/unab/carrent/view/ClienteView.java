package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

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
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Panel Principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Elementos de la interfaz
        JLabel titulo = new JLabel("CLIENTES");
        titulo.setFont(new Font("SanSerif", Font.BOLD, 20));

        JTextField cedula = new JTextField(20); // 10 (?)
        JTextField nombre = new JTextField(20);

        JComboBox<String> vigente = new JComboBox<>(new String[] {"true", "false"});

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        // PANEL DEL FORMULARIO
        JPanel panelFormulario = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // Configuración general de los componentes

        // Insets para espacio entre componentes
        gbc.insets = new Insets(10, 5, 10, 5);
        // Anclando los elementos a la izquierda
        gbc.anchor = GridBagConstraints.WEST;

        // Primera fila: Cédula
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Cédula:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(cedula, gbc);

        // Segunda fila: Nombre
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Nombre:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(nombre, gbc);

        // Tercera fila: Vigente
        JPanel panelVigente = new JPanel(new FlowLayout());

        panelVigente.add(new JLabel("¿Vigente?:"));
        panelVigente.add(vigente);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panelFormulario.add(panelVigente, gbc);

        // PANEL DE BOTONES
        JPanel panelBotones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        // Agregar componentes al panel principal
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Agregar panel principal a la ventana
        add(panelPrincipal);

        // Configurar botones
        btnGuardar.addActionListener(e -> {

            // Aqui se guarda el cliente en el csv que corresponda.
        });

        btnCancelar.addActionListener(e -> {

            // Se cierra la ventana.
            dispose();
        });
    }
}
