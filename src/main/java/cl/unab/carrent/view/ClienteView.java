package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.repository.CsvRepository;

public class ClienteView extends JDialog {

    public ClienteView(Window parent, ArrayList<Cliente> clientes,
            CsvRepository repository) {
        super(parent, "Cliente", ModalityType.APPLICATION_MODAL);
        setSize(400, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel("CLIENTES");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        JTextField cedula = new JTextField(20);
        JTextField nombre = new JTextField(20);
        JComboBox<String> vigente = new JComboBox<>(new String[] {"true", "false"});
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Cédula:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(cedula, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        panelFormulario.add(nombre, gbc);

        JPanel panelVigente = new JPanel(new FlowLayout());
        panelVigente.add(new JLabel("¿Vigente?:"));
        panelVigente.add(vigente);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(panelVigente, gbc);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);

        btnGuardar.addActionListener(e -> {
            String cedulaIngresada = cedula.getText().trim().toUpperCase();
            boolean duplicado = clientes.stream()
                    .anyMatch(c -> c.getCedula().equalsIgnoreCase(cedulaIngresada));
            if (duplicado) {
                emitirMensaje("Ya existe un cliente con esa cédula.", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Cliente cliente = new Cliente(
                        cedulaIngresada,
                        nombre.getText(),
                        Boolean.parseBoolean((String) vigente.getSelectedItem()));
                clientes.add(cliente);
                try {
                    repository.guardarClientes(clientes);
                    emitirMensaje("Cliente registrado correctamente.", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } catch (IOException ex) {
                    clientes.remove(cliente);
                    emitirMensaje("No fue posible guardar el cliente:\n" + ex.getMessage(),
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                emitirMensaje(ex.getMessage(), JOptionPane.WARNING_MESSAGE);
            }
        });

        btnCancelar.addActionListener(e -> dispose());
    }

    /** Emite los mensajes de la vista recibiendo texto y tipo. */
    public void emitirMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, "Car Rent", tipo);
    }
}
