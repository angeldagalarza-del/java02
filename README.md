# Java 02

Dos proyectos Maven con la misma estructura (capas `dominio`, `aplicacion`, `infraestructura`, `presentacion`):

| Carpeta | Qué hace |
|---|---|
| `farmacia/`  | Lee medicinas desde un archivo TXT o JSON y las muestra en consola o en una página HTML. |
| `aerolinea/` | Lee aeropuertos, aviones, vuelos, pasajeros y boletos (TXT o JSON, con cualquier nombre de archivo), valida los datos y los muestra en consola, log o HTML. |

Cada proyecto se ejecuta **desde su propia carpeta** (ahí está su `config.json`):

```bash
cd farmacia   && mvn exec:java
cd aerolinea  && mvn exec:java
mvn test      # pruebas unitarias
```

Requisitos: JDK 17 o superior y Maven.
`HolaMundo.java` es el ejercicio inicial (`javac HolaMundo.java && java HolaMundo`).
