package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.CuotaArriendo;
import cl.unab.carrent.model.Vehiculo;
import cl.unab.carrent.repository.CsvRepository;

public class ArriendoConCuotaView extends JDialog {

    private final ArrayList<Cliente> clientes;
    private final ArrayList<Vehiculo> vehiculos;
    private final ArrayList<ArriendoCuota> arriendos;
    private final CsvRepository repository;
    private final JComboBox<Cliente> comboBoxCliente = new JComboBox<>();
    private final JComboBox<Vehiculo> comboBoxVehiculo = new JComboBox<>();
    private final DefaultTableModel modeloTabla;
    private ArriendoCuota arriendoActual;

    public ArriendoConCuotaView(Window parent, ArrayList<Cliente> clientes,
            ArrayList<Vehiculo> vehiculos, ArrayList<ArriendoCuota> arriendos,
            CsvRepository repository) {
        super(parent, "Arriendo Con Cuotas", ModalityType.APPLICATION_MODAL);
        this.clientes = clientes;
        this.vehiculos = vehiculos;
        this.arriendos = arriendos;
        this.repository = repository;

        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel etiquetaTitulo = new JLabel("ARRIENDO CON CUOTAS", SwingConstants.CENTER);
        etiquetaTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        JButton btnIngresarCliente = new JButton("Ingresar nuevo cliente");

        configurarRenderer(comboBoxCliente, "Seleccione un cliente");
        configurarRenderer(comboBoxVehiculo, "Seleccione un vehículo");
        recargarClientes();
        recargarVehiculos();

        JPanel panelSuperior = new JPanel(new GridBagLayout());
        GridBagConstraints gbcSup = new GridBagConstraints();
        gbcSup.insets = new Insets(5, 10, 5, 10);
        gbcSup.gridx = 0;
        gbcSup.gridy = 0;
        gbcSup.gridwidth = 2;
        gbcSup.fill = GridBagConstraints.HORIZONTAL;
        panelSuperior.add(etiquetaTitulo, gbcSup);
        gbcSup.gridwidth = 1;
        gbcSup.anchor = GridBagConstraints.WEST;
        gbcSup.gridy = 1;
        panelSuperior.add(new JLabel("Cliente:"), gbcSup);
        gbcSup.gridx = 1;
        panelSuperior.add(new JLabel("Vehículo:"), gbcSup);
        gbcSup.gridx = 0;
        gbcSup.gridy = 2;
        gbcSup.weightx = 1;
        panelSuperior.add(comboBoxCliente, gbcSup);
        gbcSup.gridx = 1;
        panelSuperior.add(comboBoxVehiculo, gbcSup);
        gbcSup.gridx = 0;
        gbcSup.gridy = 3;
        gbcSup.weightx = 0;
        gbcSup.fill = GridBagConstraints.NONE;
        panelSuperior.add(btnIngresarCliente, gbcSup);

        JTextField textoFechaArriendo = new JTextField(
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")), 15);
        JTextField textoDiasArriendo = new JTextField(15);
        JTextField textoPrecioDia = new JTextField(15);
        JTextField textoMontoApagar = new JTextField(15);
        textoMontoApagar.setEditable(false);
        JTextField textoCantCuotas = new JTextField(20);
        JButton btnGuardarArriendo = new JButton("Guardar arriendo y mostrar cuotas >>");

        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBorder(new EmptyBorder(40, 0, 0, 0));
        GridBagConstraints gbcIzq = new GridBagConstraints();
        gbcIzq.insets = new Insets(10, 5, 10, 5);
        gbcIzq.anchor = GridBagConstraints.WEST;
        agregarCampo(panelIzquierdo, gbcIzq, 0, "Fecha Arriendo:", textoFechaArriendo);
        agregarCampo(panelIzquierdo, gbcIzq, 1, "Días:", textoDiasArriendo);
        agregarCampo(panelIzquierdo, gbcIzq, 2, "Precio por Día:", textoPrecioDia);
        agregarCampo(panelIzquierdo, gbcIzq, 3, "Cantidad de cuotas:", textoCantCuotas);
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 4;
        panelIzquierdo.add(btnGuardarArriendo, gbcIzq);
        agregarCampo(panelIzquierdo, gbcIzq, 5, "MONTO A PAGAR:", textoMontoApagar);
        gbcIzq.gridy = 6;
        gbcIzq.weighty = 1;
        gbcIzq.fill = GridBagConstraints.BOTH;
        panelIzquierdo.add(new JPanel(), gbcIzq);

        JPanel panelDerecho = new JPanel(new BorderLayout(0, 10));
        JLabel etiquetaCuotas = new JLabel("CUOTAS A PAGAR", SwingConstants.CENTER);
        etiquetaCuotas.setFont(new Font("SansSerif", Font.BOLD, 16));
        modeloTabla = new DefaultTableModel(
                new String[] {"Número", "Valor", "¿Pagado?"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tablaCuotas = new JTable(modeloTabla);
        tablaCuotas.setFillsViewportHeight(true);
        tablaCuotas.setPreferredScrollableViewportSize(new Dimension(350, 250));
        JButton btnPagarPrimeraCuota = new JButton("Pagar Primera Cuota");
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.add(btnPagarPrimeraCuota);
        panelDerecho.add(etiquetaCuotas, BorderLayout.NORTH);
        panelDerecho.add(new JScrollPane(tablaCuotas), BorderLayout.CENTER);
        panelDerecho.add(panelBoton, BorderLayout.SOUTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
        panelPrincipal.add(panelDerecho, BorderLayout.CENTER);
        add(panelPrincipal);

        btnIngresarCliente.addActionListener(e -> {
            new ClienteView(this, clientes, repository).setVisible(true);
            recargarClientes();
        });

        btnGuardarArriendo.addActionListener(e -> {
            Cliente cliente = (Cliente) comboBoxCliente.getSelectedItem();
            Vehiculo vehiculo = (Vehiculo) comboBoxVehiculo.getSelectedItem();
            if (cliente == null || vehiculo == null) {
                emitirMensaje("Debe seleccionar un cliente y un vehículo.",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int dias = Integer.parseInt(textoDiasArriendo.getText().trim());
                int precioDia = Integer.parseInt(textoPrecioDia.getText().trim());
                int cantCuotas = Integer.parseInt(textoCantCuotas.getText().trim());
                int siguienteNumero = arriendos.stream()
                        .mapToInt(ArriendoCuota::getNumArriendo).max().orElse(0) + 1;

                ArriendoCuota nuevo = new ArriendoCuota(
                        siguienteNumero, textoFechaArriendo.getText().trim(), dias, cantCuotas);
                nuevo.setCliente(cliente);
                nuevo.setVehiculo(vehiculo);
                if (!nuevo.ingresarArriendoConCuota(precioDia)) {
                    emitirMensaje(mensajeArriendoNoValido(cliente, vehiculo),
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                arriendos.add(nuevo);
                try {
                    repository.guardarArriendos(arriendos);
                    repository.guardarVehiculos(vehiculos);
                } catch (IOException ex) {
                    arriendos.remove(nuevo);
                    vehiculo.setCondicion('D');
                    // Intenta dejar los archivos en el mismo estado previo al error.
                    try {
                        repository.guardarArriendos(arriendos);
                        repository.guardarVehiculos(vehiculos);
                    } catch (IOException errorRestauracion) {
                        System.err.println("No fue posible restaurar los CSV: "
                                + errorRestauracion.getMessage());
                    }
                    emitirMensaje("No fue posible guardar el arriendo:\n" + ex.getMessage(),
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                arriendoActual = nuevo;
                textoMontoApagar.setText(Integer.toString(nuevo.obtenerMontoApagar(precioDia)));
                actualizarTabla(nuevo);
                btnGuardarArriendo.setEnabled(false);
                emitirMensaje("Arriendo registrado correctamente.", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                emitirMensaje("Días, precio y cantidad de cuotas deben ser números enteros.",
                        JOptionPane.WARNING_MESSAGE);
            } catch (IllegalArgumentException ex) {
                emitirMensaje(ex.getMessage(), JOptionPane.WARNING_MESSAGE);
            }
        });

        btnPagarPrimeraCuota.addActionListener(e -> {
            if (arriendoActual == null || arriendoActual.getListaCuotas().isEmpty()) {
                emitirMensaje("Primero debe registrar un arriendo.", JOptionPane.WARNING_MESSAGE);
                return;
            }
            CuotaArriendo primera = arriendoActual.getListaCuotas().get(0);
            if (!primera.pagarCuota(primera.getNumCuota())) {
                emitirMensaje("La primera cuota ya está pagada.", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                repository.guardarArriendos(arriendos);
                actualizarTabla(arriendoActual);
                emitirMensaje("Primera cuota pagada correctamente.", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                primera.setPagada(false);
                actualizarTabla(arriendoActual);
                emitirMensaje("No fue posible guardar el pago:\n" + ex.getMessage(),
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        pack();
        setLocationRelativeTo(parent);
    }

    // Método para hacer más fácil agregar elementos con GridBagLayout
    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila,
            String etiqueta, JTextField campo) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        panel.add(new JLabel(etiqueta), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campo, gbc);
    }

    private <T> void configurarRenderer(JComboBox<T> combo, String textoVacio) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel etiqueta = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    etiqueta.setText(textoVacio);
                }
                return etiqueta;
            }
        });
    }

    private void recargarClientes() {
        comboBoxCliente.removeAllItems();
        comboBoxCliente.addItem(null);
        for (Cliente cliente : clientes) {
            comboBoxCliente.addItem(cliente);
        }
    }

    private void recargarVehiculos() {
        comboBoxVehiculo.removeAllItems();
        comboBoxVehiculo.addItem(null);
        for (Vehiculo vehiculo : vehiculos) {
            comboBoxVehiculo.addItem(vehiculo);
        }
    }

    private String mensajeArriendoNoValido(Cliente cliente, Vehiculo vehiculo) {
        if (!cliente.getVigente()) {
            return "El cliente seleccionado no está vigente.";
        }
        if (vehiculo.getCondicion() != 'D') {
            return "El vehículo seleccionado no está disponible.";
        }
        return "No fue posible registrar el arriendo.";
    }

    private void actualizarTabla(ArriendoCuota arriendo) {
        modeloTabla.setRowCount(0);
        for (CuotaArriendo cuota : arriendo.getListaCuotas()) {
            modeloTabla.addRow(new Object[] {
                    cuota.getNumCuota(), cuota.getValorCuota(), cuota.isPagada()
            });
        }
    }

    public void emitirMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, "Car Rent", tipo);
    }
}
