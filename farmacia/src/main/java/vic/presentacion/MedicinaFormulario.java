<<<<<<< HEAD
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
=======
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
 public Jpanel getPanel(){return panel;}
    public JPanel getBtnGrabar {return btnGrabar;}
public JButton getBtnBorrar(){return btmBorrar;}
 
// Método para leer datos del formulario
public Medicina leerDatos() {
    String codigo = this.txtId.getText();
    String nombre = this.txtNombre.getText();
    double precio = Double.parseDouble(this.txtPrecio.getText());
    int stock = Integer.parseInt(this.txtStock.getText());
    String laboratorio = this.txtLaboratorio.getText();

    return new Medicina(codigo, nombre, precio, stock, laboratorio);
}

// Método para cargar datos al formulario
public void cargarDatos(Medicina medicina){
    this.txtId.setText(medicina.getId());
    this.txtNombre.setText(medicina.getNombre());
    this.txtPrecio.setText(String.valueOf(medicina.getPrecio())) ;
    this.txtStock.setText(String.valueOf(medicina.getStock())) ;
    this.txtLaboratorio.setText(medicina.getLaboratorio()) ;
    this.txtFechaVencimiento.setText(String.valueOf(medicina.getFechaVencimiento())) ;

    }
}
>>>>>>> 4d0db1e (arreglos de ventana)
