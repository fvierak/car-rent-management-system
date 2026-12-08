package cl.unab.carrent.view;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class ArriendoConCuotaView extends JDialog{
    
    public ArriendoConCuotaView(JFrame parent) {

        // Config de la ventana
        super(parent, "Arriendo Con Cuotas", true);
        setMinimumSize(new Dimension(1000, 800));
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Panel Principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        // Elementos de la interfaz


        add(panelPrincipal);

        // Probaré pack para settear el tamaño de la ventana.
            // Esto se usa en vez de setsize
        pack();
        setLocationRelativeTo(parent);  // Esto debe estar después de pack()
        setVisible(true);
    }
}
