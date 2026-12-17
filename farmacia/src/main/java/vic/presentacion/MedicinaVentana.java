package vic.presentacion;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Medicina;

public class MedicinaVentana implements MedicinaSalida {
    // Atributos
    private String titulo;
    private int largo;
    private int alto;

    // Constructores
    public MedicinaVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(10, 10)); // 1. Configurar BorderLayout

        // Configurar la tabla
        String[] columnas = {"Código", "Medicina", "Laboratorio", "Precio", "Cantidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : lista) {
            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio(),
                medicina.getPrecio(),
                medicina.getCantidad()
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        JScrollPane panelTabla = new JScrollPane(tabla);

        // 2. Crear el formulario y agregar ambos a la ventana
        MedicinaFormulario formulario = new MedicinaFormulario();
        ventana.add(formulario.getPanel(), BorderLayout.WEST);   // Formulario a la izquierda
        ventana.add(panelTabla, BorderLayout.CENTER);            // Tabla en el centro

        ventana.setVisible(true);
    }
}
