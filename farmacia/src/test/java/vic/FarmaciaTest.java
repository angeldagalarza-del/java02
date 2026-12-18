package vic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioTXT;
import vic.presentacion.MedicinaHTML;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FarmaciaTest {

    @TempDir
    Path tmp;

    @Test
    void leeTxt() throws Exception {
        Path f = tmp.resolve("d.txt");
        Files.writeString(f, "P23;Paracetamol Forte;BAYER;0.95;15\n\nA10;Acetaminofen;MK;1.45;20\n");
        List<Medicina> lista = new MedicinaRepositorioTXT(f.toString()).getAll();
        assertEquals(2, lista.size());
        assertEquals("A10", lista.get(1).getCodigo());
        assertEquals(1.45, lista.get(1).getPrecio(), 0.0001);
    }

    @Test
    void leeJsonConNumerosComoTexto() throws Exception {
        Path f = tmp.resolve("d.json");
        Files.writeString(f, "[{\"codigo\":\"P23\",\"nombre\":\"X\",\"laboratorio\":\"Y\",\"precio\":\"0.95\",\"cantidad\":\"15\"}]");
        MedicinaRepositorio repo = new MedicinaRepositorioJSON(f.toString());
        assertEquals(15, repo.getAll().get(0).getCantidad());
    }

    @Test
    void errorClaroSiFaltaUnCampo() throws Exception {
        Path f = tmp.resolve("m.json");
        Files.writeString(f, "[{\"codigo\":\"P23\"}]");
        RuntimeException e = assertThrows(RuntimeException.class, () -> new MedicinaRepositorioJSON(f.toString()).getAll());
        assertTrue(e.getMessage().contains("nombre"));
    }

    @Test
    void errorSiTxtTieneMenosCampos() throws Exception {
        Path f = tmp.resolve("m.txt");
        Files.writeString(f, "P23;Solo;tres\n");
        assertThrows(RuntimeException.class, () -> new MedicinaRepositorioTXT(f.toString()).getAll());
    }

    @Test
    void generaHtmlDesdePlantilla() throws Exception {
        Path plantilla = tmp.resolve("p.txt");
        Path salida = tmp.resolve("s.html");
        Files.writeString(plantilla, "<html><body><ListaMedicinas></body></html>");
        new MedicinaHTML(plantilla.toString(), salida.toString())
                .show(List.of(new Medicina("A<1", "Aspirina", "MK", 0.5, 25)));
        String html = Files.readString(salida);
        assertTrue(html.contains("<td>Aspirina</td>"));
        assertTrue(html.contains("A&lt;1"));
        assertTrue(html.contains("0.50"));
        assertFalse(html.contains("<ListaMedicinas>"));
    }
}
