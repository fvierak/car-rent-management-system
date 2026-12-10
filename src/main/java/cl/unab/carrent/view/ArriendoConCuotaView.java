package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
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
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ArriendoConCuotaView extends JDialog{
    
    public ArriendoConCuotaView(JFrame parent) {

        // Config de la ventana
        super(parent, "Arriendo Con Cuotas", true);
        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // PANEL SUPERIOR
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        // Elementos de la interfaz
        JLabel etiquetaTitulo = new JLabel("ARRIENDO CON CUOTAS", SwingConstants.CENTER);
        etiquetaTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel etiquetaCliente = new JLabel("Cliente:");
        JLabel etiquetaVehiculo = new JLabel("Vehículo:");

        // TODO: Implementar el acceder a la BD y rescatar clientes existentes
            //  - Ponerle también leyenda
        JComboBox<String> comboBoxCliente = new JComboBox<>(new String[] {"Seleccione un cliente"});
        // TODO: Implementar el acceder a la BD y rescatar vehículos existentes
        JComboBox<String> comboBoxVehiculo = new JComboBox<>(new String[]{"Seleccione un vehículo"});

        JButton btnIngresarCliente = new JButton("Ingresar nuevo cliente");

        JPanel panelSuperior = new JPanel(new GridBagLayout());
        GridBagConstraints gbcSup = new GridBagConstraints();
        
        // Configuración panel superior
        // Insets para espacio entre componentes
        gbcSup.insets = new Insets(5, 10, 5, 10);

        // Primera fila panel superior
        gbcSup.gridx = 0;
        gbcSup.gridy = 0;
        gbcSup.gridwidth = 2;
        gbcSup.fill = GridBagConstraints.HORIZONTAL;

        panelSuperior.add(etiquetaTitulo, gbcSup);

        // Restablecer cantidad de columnas
        gbcSup.gridwidth = 1;
        gbcSup.anchor = GridBagConstraints.WEST;

        // Segunda fila panel superior
        gbcSup.gridx = 0;
        gbcSup.gridy = 1;

        panelSuperior.add(etiquetaCliente, gbcSup);

        gbcSup.gridx = 1;
        panelSuperior.add(etiquetaVehiculo, gbcSup);

        // Tercera fila panel superior
        gbcSup.gridx = 0;
        gbcSup.gridy = 2;
        gbcSup.weightx = 1.0;

        
        panelSuperior.add(comboBoxCliente, gbcSup);

        gbcSup.gridx = 1;
        panelSuperior.add(comboBoxVehiculo, gbcSup);

        // Cuarta fila panel superior
        gbcSup.gridx = 0;
        gbcSup.gridy = 3;
        gbcSup.weightx = 0;
        gbcSup.fill = GridBagConstraints.NONE;

        panelSuperior.add(btnIngresarCliente, gbcSup);

        // PANEL IZQUIERDO
        JLabel etiquetaFechaArriendo = new JLabel("Fecha Arriendo:");
        JTextField textoFechaArriendo = new JTextField(15);

        JLabel etiquetaDiasArriendo = new JLabel("Días:");
        JTextField textoDiasArriendo = new JTextField(15);

        JLabel etiquetaPrecioDia = new JLabel("Precio por Día:");
        JTextField textoPrecioDia = new JTextField(15);

        JLabel etiquetaMontoApagar = new JLabel("MONTO A PAGAR:");
        JTextField textoMontoApagar = new JTextField(15);

        // El monto debería calcularse automáticamente
        textoMontoApagar.setEditable(false);

        JLabel etiquetaCantCuotas = new JLabel("Cantidad de cuotas:");
        JTextField textoCantCuotas = new JTextField(20);

        JButton btnGuardarArriendo = new JButton("Guardar arriendo y mostrar cuotas >>");

        // Configuración panel izquierdo
        JPanel panelIzquierdo = new JPanel(new GridBagLayout());

        panelIzquierdo.setBorder(new EmptyBorder(40, 0, 0, 0));

        GridBagConstraints gbcIzq = new GridBagConstraints();

        gbcIzq.insets = new Insets(10, 5, 10, 5);
        gbcIzq.anchor = GridBagConstraints.WEST;

        // Primera fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 0;
        panelIzquierdo.add(etiquetaFechaArriendo, gbcIzq);

        gbcIzq.gridx = 1;
        gbcIzq.fill = GridBagConstraints.HORIZONTAL;
        panelIzquierdo.add(textoFechaArriendo, gbcIzq);

        // Segunda fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 1;
        panelIzquierdo.add(etiquetaDiasArriendo, gbcIzq);

        gbcIzq.gridx = 1;
        gbcIzq.fill = GridBagConstraints.HORIZONTAL;
        panelIzquierdo.add(textoDiasArriendo, gbcIzq);

        // Tercera fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 2;
        panelIzquierdo.add(etiquetaPrecioDia, gbcIzq);

        gbcIzq.gridx = 1;
        gbcIzq.fill = GridBagConstraints.HORIZONTAL;
        panelIzquierdo.add(textoPrecioDia, gbcIzq);
        
        // Cuarta fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 3;
        panelIzquierdo.add(etiquetaMontoApagar, gbcIzq);

        gbcIzq.gridx = 1;
        gbcIzq.fill = GridBagConstraints.HORIZONTAL;
        panelIzquierdo.add(textoMontoApagar, gbcIzq);

        // Quinta fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 4;
        panelIzquierdo.add(etiquetaCantCuotas, gbcIzq);

        gbcIzq.gridx = 1;
        gbcIzq.fill = GridBagConstraints.HORIZONTAL;
        panelIzquierdo.add(textoCantCuotas, gbcIzq);
        
        // Sexta fila panel izquierdo
        gbcIzq.gridx = 0;
        gbcIzq.gridy = 5;
        // gbcIzq.gridwidth = 2;
        // gbcIzq.fill = GridBagConstraints.HORIZONTAL;

        panelIzquierdo.add(btnGuardarArriendo, gbcIzq);

        // Componente vacío para absorber espacio vertical
        gbcIzq.gridy = 6;
        gbcIzq.weighty = 1.0;
        gbcIzq.fill = GridBagConstraints.BOTH;

        panelIzquierdo.add(new JPanel(), gbcIzq);
        
        // PANEL DERECHO
        JPanel panelDerecho = new JPanel(new BorderLayout(0, 10));
        
        JLabel etiquetaCuotasApagar = new JLabel("CUOTAS A PAGAR", SwingConstants.CENTER);

        etiquetaCuotasApagar.setFont(
            new Font("SansSerif", Font.BOLD, 16)
        );

        // Configuración de la tabla
        // Definir columnas
        String[] columnas = {"Número", "Valor", "¿Pagado?"};

        DefaultTableModel modelotabla = new DefaultTableModel(columnas, 0) {
            // Hacer que la tabla no sea editable directamente
            @Override 
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tablaCuotas = new JTable(modelotabla);

        tablaCuotas.setFillsViewportHeight(true);

        tablaCuotas.setPreferredScrollableViewportSize(
            new Dimension(350, 250)
        );

        JScrollPane scrollTabla = new JScrollPane(tablaCuotas);

        JButton btnPagarPrimeraCuota = new JButton("Pagar Primera Cuota");

        // Panel para el botón inferior
        JPanel panelBotonesCuotas = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        panelBotonesCuotas.add(btnPagarPrimeraCuota);
        
        // Organizar panel derecho
        panelDerecho.add(etiquetaCuotasApagar, BorderLayout.NORTH);
        panelDerecho.add(scrollTabla, BorderLayout.CENTER);
        panelDerecho.add(panelBotonesCuotas, BorderLayout.SOUTH);

        // Agregar componentes al panel principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelIzquierdo, BorderLayout.WEST);
        panelPrincipal.add(panelDerecho, BorderLayout.CENTER);
        // panelPrincipal.add(, BorderLayout.EAST);

        add(panelPrincipal);

        
        // =========================================
        // EVENTOS
        // =========================================
        // TODO: CONFIGURAR BOTONES

        btnIngresarCliente.addActionListener(e -> {
            // TODO: Abrir ClienteView
        });

        btnGuardarArriendo.addActionListener(e -> {
            // TODO: Guardar arriendo y generar cuotas
        });

        btnPagarPrimeraCuota.addActionListener(e -> {
            // TODO: Registrar pago de la primera cuota
        });


        // CONFIGURACIÓN FINAL DE LA VENTANA
        pack();
        setLocationRelativeTo(parent);
    }
}
