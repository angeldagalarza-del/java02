package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** Formulario que crea una caja de texto por cada campo (sirve para las 5 entidades). */
public class Formulario {
    // Atributos
    private final JPanel panel;

    // Constructor
    public Formulario(String[] campos) {
        JPanel cuadricula = new JPanel(new GridLayout(campos.length + 1, 2, 5, 8));
        cuadricula.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<JTextField> cajas = new ArrayList<>();
        for (String campo : campos) {
            JTextField caja = new JTextField(12);
            cuadricula.add(new JLabel(campo + ":"));
            cuadricula.add(caja);
            cajas.add(caja);
        }

        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");
        btnGrabar.addActionListener(e ->
            JOptionPane.showMessageDialog(cuadricula, "Grabar todavía no está implementado."));
        btnBorrar.addActionListener(e -> cajas.forEach(c -> c.setText("")));
        cuadricula.add(btnGrabar);
        cuadricula.add(btnBorrar);

        // NORTH evita que las cajas se estiren
        this.panel = new JPanel(new BorderLayout());
        this.panel.add(cuadricula, BorderLayout.NORTH);
    }

    // Métodos
    public JPanel getPanel() { return panel; }
}
