package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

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
        JScrollPane panel = new JScrollPane(tabla);
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
