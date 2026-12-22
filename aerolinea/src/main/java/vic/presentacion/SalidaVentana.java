package vic.presentacion;

import vic.dominio.ArchivoException;
import vic.dominio.Registro;

import java.awt.BorderLayout;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/** Salida en una ventana: una pestaña por tipo de dato y otra para los errores. */
public class SalidaVentana implements Salida {
    // Atributos
    private final String titulo;
    private final int largo;
    private final int alto;
    private final List<String> titulos = new ArrayList<>();
    private final List<List<? extends Registro>> datos = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    // Constructor
    public SalidaVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void mostrar(String titulo, List<? extends Registro> elementos) {
        titulos.add(titulo);
        datos.add(elementos);
    }

    @Override
    public void error(String mensaje) { errores.add(mensaje); }

    @Override
    public void cerrar() throws ArchivoException {
        if (GraphicsEnvironment.isHeadless())
            throw new ArchivoException("Este equipo no tiene entorno gráfico: use consola, log o html.");
        SwingUtilities.invokeLater(this::dibujar);
    }

    private void dibujar() {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();
        for (int i = 0; i < datos.size(); i++) {
            List<? extends Registro> elementos = datos.get(i);
            // El título llega como "Vuelos (...)": la pestaña usa solo la primera palabra
            String nombre = titulos.get(i).split(" ")[0];
            JPanel pagina = new JPanel(new BorderLayout(10, 10));
            if (!elementos.isEmpty()) {
                String[] columnas = elementos.get(0).aMapa().keySet().toArray(new String[0]);
                pagina.add(new Formulario(columnas).getPanel(), BorderLayout.WEST);
                pagina.add(new Tabla(columnas, elementos).getPanel(), BorderLayout.CENTER);
            }
            pestanas.addTab(nombre, pagina);
        }
        if (!errores.isEmpty()) {
            JTextArea area = new JTextArea(String.join("\n", errores));
            area.setEditable(false);
            pestanas.addTab("Errores", new JScrollPane(area));
        }

        ventana.add(pestanas);
        ventana.setVisible(true);
    }
}
