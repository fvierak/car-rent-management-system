package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.Arriendo;

public class PagarCuotaView extends JDialog {

    // Componentes de la interfaz
    private JComboBox<Cliente> cboClientes;

    private JList<Arriendo> lstArriendos;
    private DefaultListModel<Arriendo> modeloArriendos;

    private JTable tblCuotas;
    private DefaultTableModel modeloCuotas;

    private JButton btnMostrarPagos;
    private JButton btnRealizarPago;

    public PagarCuotaView(Window parent) {

        // Configuración de la ventana
        super(parent, "Pagar cuotas de arriendo",
              ModalityType.APPLICATION_MODAL);

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        // =========================================
        // TÍTULO
        // =========================================

        JLabel lblTitulo = new JLabel("PAGAR CUOTAS ARRIENDOS");

        lblTitulo.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(lblTitulo, gbc);

        // =========================================
        // SELECCIÓN DE CLIENTE
        // =========================================

        JComboBox<String> cboClientes = new JComboBox<>(new String[] {"Seleccione un cliente"});

        cboClientes.setPreferredSize(
            new Dimension(350, 30)
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;

        panel.add(cboClientes, gbc);

        // =========================================
        // PANEL DE ARRIENDOS
        // =========================================

        JPanel panelArriendos = new JPanel(new BorderLayout(5, 5));

        JLabel lblArriendos = new JLabel("Seleccione arriendo:");

        modeloArriendos = new DefaultListModel<>();

        lstArriendos = new JList<>(modeloArriendos);

        lstArriendos.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollArriendos = new JScrollPane(lstArriendos);

        scrollArriendos.setPreferredSize(
            new Dimension(150, 200)
        );

        panelArriendos.add(lblArriendos, BorderLayout.NORTH);
        panelArriendos.add(scrollArriendos, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        panel.add(panelArriendos, gbc);

        // =========================================
        // BOTÓN MOSTRAR PAGOS
        // =========================================

        btnMostrarPagos = new JButton(
            "Mostrar pagos >>>"
        );

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(btnMostrarPagos, gbc);

        // =========================================
        // PANEL DE PAGOS
        // =========================================

        JPanel panelPagos = new JPanel(new BorderLayout(5, 5));

        JLabel lblPagos = new JLabel(
            "P A G O S",
            SwingConstants.CENTER
        );

        lblPagos.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );

        String[] columnas = {
            "Seleccionar",
            "Número",
            "Valor",
            "¿Pagada?"
        };

        // Modelo de datos de la tabla
        modeloCuotas = new DefaultTableModel(columnas, 0) {

            @Override
            public Class<?> getColumnClass(int columnIndex) {

                return switch (columnIndex) {
                    case 0, 3 -> Boolean.class;
                    case 1, 2 -> Integer.class;
                    default -> Object.class;
                };
            }

            @Override
            public boolean isCellEditable(int row, int column) {

                // Solo permite seleccionar cuotas no pagadas
                return column == 0
                    && !Boolean.TRUE.equals(getValueAt(row, 3));
            }

            @Override
            public void setValueAt(Object value, int row, int column) {

                // Permite seleccionar solo una cuota a la vez
                if (column == 0 && Boolean.TRUE.equals(value)) {

                    for (int i = 0; i < getRowCount(); i++) {

                        if (i != row) {
                            super.setValueAt(false, i, 0);
                        }
                    }
                }

                super.setValueAt(value, row, column);
            }
        };

        tblCuotas = new JTable(modeloCuotas);
        tblCuotas.setFillsViewportHeight(true);

        tblCuotas.setRowHeight(25);

        tblCuotas.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollCuotas = new JScrollPane(tblCuotas);

        scrollCuotas.setPreferredSize(
            new Dimension(350, 200)
        );

        panelPagos.add(lblPagos, BorderLayout.NORTH);
        panelPagos.add(scrollCuotas, BorderLayout.CENTER);

        // Botón realizar pago
        btnRealizarPago = new JButton("Realizar pago");

        JPanel panelBotonPago = new JPanel(
            new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT)
        );

        panelBotonPago.add(btnRealizarPago);

        panelPagos.add(panelBotonPago, BorderLayout.SOUTH);

        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        panel.add(panelPagos, gbc);

        // =========================================
        // CONFIGURACIÓN FINAL
        // =========================================

        setContentPane(panel);

        pack();

        setMinimumSize(getSize());

        setLocationRelativeTo(parent);
    }

    // =========================================
    // GETTERS DE LOS COMPONENTES
    // =========================================

    public JComboBox<Cliente> getCboClientes() {
        return cboClientes;
    }

    public JList<Arriendo> getLstArriendos() {
        return lstArriendos;
    }

    public DefaultListModel<Arriendo> getModeloArriendos() {
        return modeloArriendos;
    }

    public JTable getTblCuotas() {
        return tblCuotas;
    }

    public DefaultTableModel getModeloCuotas() {
        return modeloCuotas;
    }

    public JButton getBtnMostrarPagos() {
        return btnMostrarPagos;
    }

    public JButton getBtnRealizarPago() {
        return btnRealizarPago;
    }
}