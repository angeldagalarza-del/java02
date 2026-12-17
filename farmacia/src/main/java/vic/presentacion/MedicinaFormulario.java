package vic.presentacion;

import java.awt.GridLayout;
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

        // Creación de panel que contiene el formulario
       this.panel = new JPanel(new GridLayout(6, 2, 5, 5));


        panel.add(lblCodigo);
        panel.add(txtCodigo);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblLaboratorio);
        panel.add(txtLaboratorio);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblCantidad);
        panel.add(txtCantidad);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos
    public JPanel getPanel() {
        return panel;
    }
}
