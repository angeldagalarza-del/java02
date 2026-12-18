# Aerolínea

Lee archivos de **aeropuertos, aviones, vuelos, pasajeros y boletos** en TXT o JSON (con cualquier nombre de archivo),
valida cada registro y muestra el resultado en **consola, log o HTML**.

## Ejecutar (desde esta carpeta)
```bash
mvn exec:java                                          # lee los archivos de config.json, salida según config.json
mvn exec:java -Dexec.args="consola"                    # cambia el medio de salida: consola | log | html
mvn exec:java -Dexec.args="preguntar"                  # pregunta el medio de salida por teclado
mvn exec:java -Dexec.args="datos/mis_pasajeros.dat pasajero log"   # un solo archivo: <archivo> <tipo> [salida]
mvn test
```
`<tipo>` = `aeropuerto`, `avion`, `vuelo`, `pasajero` o `boleto`.

## config.json
| Campo | Valores |
|---|---|
| `tipoArchivo` | `AUTO` (detecta por contenido), `JSON` o `TXT` |
| `tipoSalida` | `CONSOLA`, `LOG`, `HTML` o `PREGUNTAR` |
| `nombreArchivoHTML` / `nombrePlantillaHTML` | página generada y su plantilla (marca `<ListaAerolinea>`) |
| `nombreArchivoLog` | archivo de log (se va agregando al final) |
| `archivos` | lista de `{ "nombreArchivo": ..., "tipoDato": ... }` |

Formato TXT: 1.ª línea = nombres de los campos; luego un registro por línea. Separador `;`, `,` o tabulación; las líneas que empiezan con `#` se ignoran.

## Capas
- `dominio`: entidades (`Aeropuerto`, `Avion`, `Vuelo`, `Pasajero`, `Boleto`), `TipoDato`, `Regla`, `Configuracion`, excepciones
- `aplicacion`: `ConfiguracionFactory`, `RepositorioFactory`, `SalidaFactory`, `Validador`, `Cargador`, `Resultado`
- `infraestructura`: `Repositorio` (interfaz), `RepositorioJSON` (Gson), `RepositorioTXT`, `Archivos`
- `presentacion`: `Salida` (interfaz), `SalidaConsola`, `SalidaLog`, `SalidaHtml`, `SelectorSalida`

## Errores que maneja
Archivo inexistente o vacío, JSON mal formado, tipo de dato desconocido y registros inválidos (campo vacío, cédula/teléfono ≠ 10 dígitos,
fecha o hora inexistente, número ≤ 0). Los registros inválidos no detienen el programa: se informan por el medio de salida elegido.
