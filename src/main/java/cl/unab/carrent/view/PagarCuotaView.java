package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.CuotaArriendo;
import cl.unab.carrent.repository.CsvRepository;

public class PagarCuotaView extends JDialog {

    private final JComboBox<Cliente> cboClientes = new JComboBox<>();
    private final JList<ArriendoCuota> lstArriendos;
    private final DefaultListModel<ArriendoCuota> modeloArriendos = new DefaultListModel<>();
    private final JTable tblCuotas;
    private final DefaultTableModel modeloCuotas;
    private final JButton btnMostrarPagos = new JButton("Mostrar pagos >>>");
    private final JButton btnRealizarPago = new JButton("Realizar pago");
    private final ArrayList<ArriendoCuota> arriendos;
    private final CsvRepository repository;

    public PagarCuotaView(Window parent, ArrayList<Cliente> clientes,
            ArrayList<ArriendoCuota> arriendos, CsvRepository repository) {
        super(parent, "Pagar cuotas de arriendo", ModalityType.APPLICATION_MODAL);
        this.arriendos = arriendos;
        this.repository = repository;
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lblTitulo = new JLabel("PAGAR CUOTAS ARRIENDOS");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(lblTitulo, gbc);

        cboClientes.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel etiqueta = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    etiqueta.setText("Seleccione un cliente");
                }
                return etiqueta;
            }
        });
        cboClientes.addItem(null);
        for (Cliente cliente : clientes) {
            cboClientes.addItem(cliente);
        }
        cboClientes.setPreferredSize(new Dimension(350, 30));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        panel.add(cboClientes, gbc);

        JPanel panelArriendos = new JPanel(new BorderLayout(5, 5));
        panelArriendos.add(new JLabel("Seleccione arriendo:"), BorderLayout.NORTH);
        lstArriendos = new JList<>(modeloArriendos);
        lstArriendos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollArriendos = new JScrollPane(lstArriendos);
        scrollArriendos.setPreferredSize(new Dimension(180, 200));
        panelArriendos.add(scrollArriendos, BorderLayout.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(panelArriendos, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnMostrarPagos, gbc);

        JPanel panelPagos = new JPanel(new BorderLayout(5, 5));
        JLabel lblPagos = new JLabel("P A G O S", SwingConstants.CENTER);
        lblPagos.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelPagos.add(lblPagos, BorderLayout.NORTH);

        modeloCuotas = new DefaultTableModel(
                new String[] {"Seleccionar", "Número", "Valor", "¿Pagada?"}, 0) {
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
                return column == 0 && !Boolean.TRUE.equals(getValueAt(row, 3));
            }

            @Override
            public void setValueAt(Object value, int row, int column) {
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
        scrollCuotas.setPreferredSize(new Dimension(350, 200));
        panelPagos.add(scrollCuotas, BorderLayout.CENTER);
        JPanel panelBotonPago = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        panelBotonPago.add(btnRealizarPago);
        panelPagos.add(panelBotonPago, BorderLayout.SOUTH);
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(panelPagos, gbc);

        cboClientes.addActionListener(e -> cargarArriendosDelCliente());
        lstArriendos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                modeloCuotas.setRowCount(0);
            }
        });
        btnMostrarPagos.addActionListener(e -> {
            ArriendoCuota seleccionado = lstArriendos.getSelectedValue();
            if (seleccionado == null) {
                emitirMensaje("Debe seleccionar un arriendo.", JOptionPane.WARNING_MESSAGE);
                return;
            }
            cargarCuotas(seleccionado);
        });
        btnRealizarPago.addActionListener(e -> realizarPago());

        setContentPane(panel);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(parent);
    }

    private void cargarArriendosDelCliente() {
        modeloArriendos.clear();
        modeloCuotas.setRowCount(0);
        Cliente seleccionado = (Cliente) cboClientes.getSelectedItem();
        if (seleccionado == null) {
            return;
        }
        for (ArriendoCuota arriendo : arriendos) {
            if (arriendo.getCliente() == seleccionado
                    || arriendo.getCliente().getCedula().equalsIgnoreCase(seleccionado.getCedula())) {
                modeloArriendos.addElement(arriendo);
            }
        }
    }

    private void cargarCuotas(ArriendoCuota arriendo) {
        modeloCuotas.setRowCount(0);
        for (CuotaArriendo cuota : arriendo.getListaCuotas()) {
            modeloCuotas.addRow(new Object[] {
                    false, cuota.getNumCuota(), cuota.getValorCuota(), cuota.isPagada()
            });
        }
    }

    private void realizarPago() {
        ArriendoCuota arriendo = lstArriendos.getSelectedValue();
        if (arriendo == null) {
            emitirMensaje("Debe seleccionar un arriendo.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer numeroCuota = null;
        for (int fila = 0; fila < modeloCuotas.getRowCount(); fila++) {
            if (Boolean.TRUE.equals(modeloCuotas.getValueAt(fila, 0))) {
                numeroCuota = (Integer) modeloCuotas.getValueAt(fila, 1);
                break;
            }
        }
        if (numeroCuota == null) {
            emitirMensaje("Debe marcar una cuota pendiente.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CuotaArriendo cuotaSeleccionada = null;
        for (CuotaArriendo cuota : arriendo.getListaCuotas()) {
            if (cuota.getNumCuota() == numeroCuota) {
                cuotaSeleccionada = cuota;
                break;
            }
        }
        if (cuotaSeleccionada == null || !cuotaSeleccionada.pagarCuota(numeroCuota)) {
            emitirMensaje("La cuota no existe o ya se encuentra pagada.",
                    JOptionPane.WARNING_MESSAGE);
            cargarCuotas(arriendo);
            return;
        }

        try {
            repository.guardarArriendos(arriendos);
            cargarCuotas(arriendo);
            emitirMensaje("Cuota pagada correctamente.", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            cuotaSeleccionada.setPagada(false);
            cargarCuotas(arriendo);
            emitirMensaje("No fue posible guardar el pago:\n" + ex.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public JComboBox<Cliente> getCboClientes() {
        return cboClientes;
    }

    public JList<ArriendoCuota> getLstArriendos() {
        return lstArriendos;
    }

    public DefaultListModel<ArriendoCuota> getModeloArriendos() {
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

    public void emitirMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, "Car Rent", tipo);
    }
}
