package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {
   
    // Atributos
    private JScrollPane panel;
    
    // Constructores
    public MedicinaTabla(List<Medicina> lista) {
        // Configurar el modelo de datos de la tabla
        String[] columnas = {"Código", "Medicina", "Laboratorio", "Precio","Cantidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Medicina medicina : lista) {
            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio(),
                medicina.getPrecio(),
                medicina.getCantidad(),
            };
            modelo.addRow(fila);
        }
        // Construir la tabla
        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla); // Se usa 'this.panel' para asignar al atributo
    }
    
    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }
}
