package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MedicinaFormulario {

    // Atributos
    private JPanel panel;

    // Constructor
    public MedicinaFormulario() {
        // Creación de etiquetas y campos
        JLabel lblCodigo = new JLabel("Código:");
        JTextField txtCodigo = new JTextField(12);

        JLabel lblNombre = new JLabel("Medicina:");
        JTextField txtNombre = new JTextField(12);

        JLabel lblLaboratorio = new JLabel("Laboratorio:");
        JTextField txtLaboratorio = new JTextField(12);

        JLabel lblPrecio = new JLabel("Precio:");
        JTextField txtPrecio = new JTextField(12);

        JLabel lblCantidad = new JLabel("Cantidad:");
        JTextField txtCantidad = new JTextField(12);

        // Creación de botones
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Panel interno con la cuadrícula de 6x2
        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 5, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelCampos.add(lblCodigo);
        panelCampos.add(txtCodigo);

        panelCampos.add(lblNombre);
        panelCampos.add(txtNombre);

        panelCampos.add(lblLaboratorio);
        panelCampos.add(txtLaboratorio);

        panelCampos.add(lblPrecio);
        panelCampos.add(txtPrecio);

        panelCampos.add(lblCantidad);
        panelCampos.add(txtCantidad);

        panelCampos.add(btnGrabar);
        panelCampos.add(btnBorrar);

        // Panel principal que mantiene el formulario compacto arriba a la izquierda
        this.panel = new JPanel(new BorderLayout());
        this.panel.add(panelCampos, BorderLayout.NORTH);
    }

    // Métodos
    public JPanel getPanel() {
        return panel;
    }
}
