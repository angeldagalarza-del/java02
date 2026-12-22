package vic.presentacion;

import vic.dominio.Registro;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** Tabla con desplazamiento para cualquier tipo de registro. */
public class Tabla {
    // Atributos
    private final JScrollPane panel;

    // Constructor
    public Tabla(String[] columnas, List<? extends Registro> elementos) {
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Registro r : elementos) modelo.addRow(r.aMapa().values().toArray());
        this.panel = new JScrollPane(new JTable(modelo));
    }

    // Métodos
    public JScrollPane getPanel() { return panel; }
}
