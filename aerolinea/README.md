# Aerolínea

Lee archivos de **aeropuertos, aviones, vuelos, pasajeros y boletos** en TXT o JSON (con cualquier nombre de archivo),
valida cada registro y muestra el resultado en **consola, log o HTML**.

## Ejecutar (desde esta carpeta)
```bash
mvn exec:java                                          # lee los archivos de config.json, salida según config.json
mvn exec:java -Dexec.args="consola"                    # cambia el medio de salida: consola | log | html | ventana
mvn exec:java -Dexec.args="preguntar"                  # pregunta el medio de salida por teclado
mvn exec:java -Dexec.args="datos/mis_pasajeros.dat pasajero log"   # un solo archivo: <archivo> <tipo> [salida]
mvn test
```
`<tipo>` = `aeropuerto`, `avion`, `vuelo`, `pasajero` o `boleto`.

## Base de datos MySQL con Docker
```bash
docker compose -f datos/docker.dml/compose.yml up -d     # crea MySQL (puerto 3308) y carga init.sql
docker compose -f datos/docker.dml/compose.yml logs -f   # esperar "ready for connections" (Ctrl+C para salir)
mvn exec:java                                            # lee de la base porque config.json dice "BD"
docker compose -f datos/docker.dml/compose.yml down      # apaga (agregar -v borra los datos y vuelve a cargar init.sql)
```
Para volver a leer archivos, cambie `"tipoEntrada"` a `"AUTO"`.

## config.json
| Campo | Valores |
|---|---|
| `tipoEntrada` | `BD` (MySQL), `AUTO` (detecta por contenido), `JSON` o `TXT` |
| `DB_Database` / `DB_User` / `DB_Password` | conexión a MySQL (solo con `BD`) |
| `tipoSalida` | `CONSOLA`, `LOG`, `HTML`, `VENTANA` o `PREGUNTAR` |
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
