package vic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import vic.aplicacion.Cargador;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.RepositorioFactory;
import vic.aplicacion.Resultado;
import vic.aplicacion.Validador;
import vic.dominio.*;
import vic.presentacion.SalidaHtml;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AerolineaTest {

    @TempDir
    Path tmp;

    private Configuracion config() {
        return new Configuracion("AUTO", "CONSOLA", "s.html", "p.txt", "s.log", List.of());
    }

    private String escribir(String nombre, String texto) throws Exception {
        Path f = tmp.resolve(nombre);
        Files.writeString(f, texto);
        return f.toString();
    }

    @Test
    void detectaFormatoPorContenidoNoPorNombre() throws Exception {
        assertEquals("JSON", RepositorioFactory.detectar(escribir("a.txt", "[{\"x\":1}]")));
        assertEquals("TXT", RepositorioFactory.detectar(escribir("b.json", "a;b\n1;2")));
    }

    @Test
    void leeJsonConGson() throws Exception {
        String f = escribir("a.dat", "[{\"codigo\":\"B1\",\"cedula\":\"1712345670\",\"vuelo\":\"V1\",\"asiento\":\"1A\",\"precio\":45.0}]");
        Resultado r = Cargador.cargar(config(), f, TipoDato.BOLETO);
        assertEquals(1, r.getValidos().size());
        assertEquals("JSON", r.getFormato());
    }

    @Test
    void leeTxtConCualquierSeparador() throws Exception {
        String f = escribir("p.dat", "cedula,nombre,apellido,nacionalidad,telefono\n1712345670,Juan,Pérez,Ecuatoriana,0987654300\n");
        Resultado r = Cargador.cargar(config(), f, TipoDato.PASAJERO);
        assertEquals(1, r.getValidos().size());
        assertEquals("TXT", r.getFormato());
    }

    @Test
    void separaValidosDeRechazados() throws Exception {
        String f = escribir("v.json",
            "[{\"codigo\":\"V1\",\"matricula\":\"HC\",\"origen\":\"UIO\",\"destino\":\"GYE\",\"fecha\":\"2026-12-10\",\"hora\":\"6:30\"},"
          + "{\"codigo\":\"V2\",\"matricula\":\"HC\",\"origen\":\"UIO\",\"destino\":\"GYE\",\"fecha\":\"2026-13-45\",\"hora\":\"6:30\"},"
          + "{\"codigo\":\"V3\",\"origen\":\"UIO\",\"destino\":\"GYE\",\"fecha\":\"2026-12-10\",\"hora\":\"25:99\"}]");
        Resultado r = Cargador.cargar(config(), f, TipoDato.VUELO);
        assertEquals(1, r.getValidos().size());
        assertEquals(2, r.getErrores().size());
        assertTrue(r.getErrores().get(0).contains("fecha"));
        assertTrue(r.getErrores().get(1).contains("matricula"));
    }

    @Test
    void validadorRechazaCedulaCorta() {
        Map<String, String> m = Map.of("cedula", "123", "nombre", "A", "apellido", "B",
                "nacionalidad", "C", "telefono", "0987654300");
        assertThrows(DatoInvalidoException.class, () -> Validador.validar(TipoDato.PASAJERO, m, 1));
    }

    @Test
    void archivoInexistenteYJsonMalFormado() throws Exception {
        assertThrows(ArchivoException.class, () -> Cargador.cargar(config(), tmp.resolve("no.json").toString(), TipoDato.VUELO));
        String malo = escribir("m.json", "[{\"codigo\":\"A\" \"nombre\":\"x\"}]");
        assertThrows(ArchivoException.class, () -> Cargador.cargar(config(), malo, TipoDato.AEROPUERTO));
    }

    @Test
    void tipoDatoDesconocido() {
        assertThrows(AerolineaException.class, () -> TipoDato.desde("banana"));
        assertDoesNotThrow(() -> TipoDato.desde("Vuelos"));
    }

    @Test
    void htmlUsaPlantillaYEscapa() throws Exception {
        String plantilla = escribir("p.txt", "<body><ListaAerolinea></body>");
        Path salida = tmp.resolve("s.html");
        SalidaHtml html = new SalidaHtml(plantilla, salida.toString());
        html.mostrar("Aeropuertos", List.of(new Aeropuerto("U<O", "Mariscal", "Quito", "Ecuador")));
        html.error("algo & algo");
        html.cerrar();
        String texto = Files.readString(salida);
        assertTrue(texto.contains("<th>codigo</th>"));
        assertTrue(texto.contains("U&lt;O"));
        assertTrue(texto.contains("algo &amp; algo"));
        assertFalse(texto.contains("<ListaAerolinea>"));
    }

    @Test
    void plantillaSinMarcaEsError() throws Exception {
        String plantilla = escribir("p.txt", "<body></body>");
        assertThrows(ArchivoException.class, () -> new SalidaHtml(plantilla, "x.html"));
    }

    @Test
    void configuracionDeBaseDeDatos() throws Exception {
        String f = escribir("bd.json", "{\"tipoEntrada\":\"BD\",\"tipoSalida\":\"LOG\",\"nombreArchivoHTML\":\"a\",\"nombrePlantillaHTML\":\"p\","
            + "\"DB_User\":\"admin\",\"archivos\":[{\"nombreArchivo\":\"x\",\"tipoDato\":\"vuelo\"}]}");
        Configuracion c = ConfiguracionFactory.get(f);
        assertTrue(c.usaBD());
        assertEquals("admin", c.getDB_User());
        assertFalse(config().usaBD());
    }

    @Test
    void configuracionSeLeeDeJson() throws Exception {
        String f = escribir("c.json", "{\"tipoSalida\":\"LOG\",\"nombreArchivoHTML\":\"a.html\",\"nombrePlantillaHTML\":\"p.txt\","
            + "\"archivos\":[{\"nombreArchivo\":\"x\",\"tipoDato\":\"vuelo\"}]}");
        Configuracion c = ConfiguracionFactory.get(f);
        assertEquals("AUTO", c.getTipoArchivo());
        assertEquals("salida.log", c.getNombreArchivoLog());
        assertEquals(1, c.getArchivos().size());
        String sinArchivos = escribir("d.json", "{\"tipoSalida\":\"LOG\",\"nombreArchivoHTML\":\"a\",\"nombrePlantillaHTML\":\"p\"}");
        assertThrows(ArchivoException.class, () -> ConfiguracionFactory.get(sinArchivos));
    }
}
