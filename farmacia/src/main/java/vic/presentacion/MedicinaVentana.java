<<<<<<< HEAD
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
        ventana.setLayout(new BorderLayout(10, 10));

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

        // Crear el formulario y envolverlo en NORTH para que los cuadros NO se estiren
        MedicinaFormulario formulario = new MedicinaFormulario();
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0)); // Margen opcional
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelIzquierdo, BorderLayout.WEST); // Formulario compacto a la izquierda
        ventana.add(panelTabla, BorderLayout.CENTER);   // Tabla en el centro

        ventana.setVisible(true);
    }
}
=======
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
        ventana.setLayout(new BorderLayout(10, 10));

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

        // Crear el formulario y envolverlo en NORTH para que los cuadros NO se estiren
        MedicinaFormulario formulario = new MedicinaFormulario();
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0)); // Margen opcional
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelIzquierdo, BorderLayout.WEST); // Formulario compacto a la izquierda
        ventana.add(panelTabla, BorderLayout.CENTER);   // Tabla en el centro

        ventana.setVisible(true);
         MedicinaFormulario formulario = new MedicinaFormulario();

        // Configuración del lienso de la ventana
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        panelIzquierdo.add(formulario.getPanel(),BorderLayout.NORTH);

        // Agregación de los objetos a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento click de la tabla de medicinas
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()){
                    Medicina medicina = tabla.getMedicinaSeleccionada();
                    if (medicina != null) formulario.cargarDatos(medicina);
                }
            }
        );

        // Configuracion del evento click en el botón grabar del formulario
        formulario.getBtnGrabar().addActionListener(
            e -> {
                Medicina medicina = formulario.getDatos();
                if (medicina != null) {
                    if (repositorio.existe(medicina.getId())) {
                        repositorio.actualizar(medicina);
                    } else {
                        repositorio.grabar(medicina);
                    }
                    tabla.cargarDatos(repositorio.getAll());
                    formulario.limpiar();
                }
            }
        );

        ventana.setVisible(true);
    }
}

    }
}
>>>>>>> 4d0db1e (arreglos de ventana)
