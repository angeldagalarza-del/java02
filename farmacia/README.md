# Farmacia

Lee medicinas (`codigo`, `nombre`, `laboratorio`, `precio`, `cantidad`) y las muestra según `config.json`.

## Ejecutar
```bash
mvn exec:java                       # usa config.json
mvn exec:java -Dexec.args="otra-config.json"
mvn test
```

## config.json
| Campo | Valores |
|---|---|
| `tipoArchivo` | `JSON` o `TXT` |
| `nombreArchivo` | `datos.json`, `datos.txt`, `medicinas.json`... |
| `tipoSalida` | `HTML` o `CONSOLA` |
| `nombreArchivoHTML` | archivo que se genera (p. ej. `lista.html`) |
| `nombrePlantillaHTML` | `PlantillaHTML.txt` (debe contener la marca `<ListaMedicinas>`) |

Formato TXT: una medicina por línea → `codigo;nombre;laboratorio;precio;cantidad`

## Capas
- `dominio`: `Medicina`, `Configuracion`
- `aplicacion`: `ConfiguracionFactory`, `MedicinaRepositorioFactory`, `MedicinaSalidaFactory`
- `infraestructura`: `MedicinaRepositorio` (interfaz), `...TXT`, `...JSON`, `Archivos`
- `presentacion`: `MedicinaSalida` (interfaz), `MedicinaConsola`, `MedicinaHTML`
