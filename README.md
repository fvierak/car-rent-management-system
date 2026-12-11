**Español** | [English](README.en.md)

# Car Rent

![Java 17](https://img.shields.io/badge/Java-17-ED8B00)
![Swing](https://img.shields.io/badge/GUI-Swing-276DC3)
![Apache Maven](https://img.shields.io/badge/Build-Apache_Maven-C71A36)
![CSV](https://img.shields.io/badge/Data-CSV-2E7D32)

Car Rent es una aplicación de escritorio desarrollada como proyecto académico en la Universidad Andrés Bello. Permite registrar clientes, arrendar vehículos en cuotas y registrar los pagos desde una interfaz Swing. Los datos se guardan en archivos CSV locales y se recuperan al volver a abrir la aplicación.

## Capturas de pantalla

### Menú principal

![Menú principal con accesos a clientes, arriendos y pagos, y controles de audio](docs/screenshots/main-menu.png)

### Registro de clientes

![Formulario de registro con cédula, nombre y estado de vigencia](docs/screenshots/customer-registration.png)

### Arriendo de vehículos

![Formulario de arriendo con selección de cliente y vehículo y tabla de cuotas generadas](docs/screenshots/vehicle-rental.png)

### Pago de cuotas

![Ventana de pagos con arriendos por cliente y una tabla de cuotas](docs/screenshots/installment-payment.png)

## Funcionalidades

- **Clientes.** Registra la cédula, el nombre y la vigencia. El formulario rechaza cédulas duplicadas y nombres vacíos. La cédula admite 7 u 8 dígitos, guion y un dígito o K. La validación comprueba el formato.
- **Arriendos.** Requiere un cliente vigente y un vehículo disponible (`D`). Valida una fecha de calendario con formato día-mes-año y solicita días y precio diario como enteros positivos. Calcula el monto como días por precio diario, asigna el siguiente número a partir del mayor ID cargado y cambia el vehículo a arrendado (`A`).
- **Cuotas y pagos.** Genera de 1 a 6 cuotas inicialmente pendientes. Reparte el residuo entero entre las primeras cuotas para conservar el total. Permite pagar la primera cuota desde el formulario de arriendo o marcar una cuota pendiente desde la ventana de pagos. El modelo rechaza un segundo pago de la misma cuota. La ventana de pagos filtra los arriendos por cliente y limpia la tabla al cambiar de selección.
- **Menú principal.** Ofrece accesos a los tres flujos, una animación automovilística retro en Java 2D con carretera en perspectiva y música WAV en bucle, con volumen ajustable y opción de silencio. Al abrir un diálogo, baja temporalmente el volumen y pausa la animación.

## Stack tecnológico

- **Java 17** como versión objetivo y **Apache Maven** para compilar y empaquetar.
- **Swing** y **AWT/Java 2D** para la interfaz, el dibujo y los eventos.
- **Java Sound** para reproducir el recurso WAV y **Java NIO** para leer y escribir CSV.
- Las funcionalidades de la aplicación utilizan bibliotecas del JDK. El POM no declara dependencias de aplicación.

## Arquitectura y estructura

`cl.unab.carrent.Main` inicia la aplicación en el hilo de eventos de Swing, carga las listas una vez y las entrega a `MainView`. Los formularios comparten esas colecciones y coordinan sus eventos invocando el modelo y `CsvRepository` directamente. El modelo concentra las reglas del arriendo y las cuotas, mientras que el repositorio traduce entre objetos y filas CSV.

```text
.
├── pom.xml
├── data/
├── docs/
│   ├── class-diagram.mmd
│   └── screenshots/
└── src/main/
    ├── java/cl/unab/carrent/
    │   ├── Main.java
    │   ├── audio/
    │   ├── model/
    │   ├── repository/
    │   └── view/
    │       └── components/
    └── resources/audio/
```

## Modelo de dominio

| Clase | Responsabilidad |
| --- | --- |
| `Cliente` | Identidad, nombre, vigencia y validación de los datos básicos. |
| `Vehiculo` | Patente no vacía y condición disponible o arrendada. |
| `Arriendo` | Número, fecha, duración, referencias al cliente y vehículo, elegibilidad y cálculo del monto. |
| `ArriendoCuota` | Especializa `Arriendo`, conserva el precio diario, genera y mantiene la lista de cuotas. |
| `CuotaArriendo` | Número, valor, estado de pago y referencia al arriendo al que pertenece. |

## Diagrama UML de clases

El diagrama muestra la herencia, las referencias a clientes y vehículos compartidos, la composición de las cuotas y las dependencias principales de la interfaz y la persistencia. Cada alta exitosa genera de 1 a 6 cuotas. La colección también puede estar vacía antes del alta o contener las cuotas recuperadas del CSV.

![Diagrama UML de clases de Car Rent](docs/class-diagram.png)

[Fuente Mermaid](docs/class-diagram.mmd) · [Mermaid Live Editor](https://mermaid.live/)

## Persistencia de datos

`CsvRepository` usa `data/` respecto del directorio de trabajo. Escribe archivos completos en UTF-8 con encabezados y campos separados por comas.

| Archivo | Columnas en orden |
| --- | --- |
| `clientes.csv` | `cedula,nombre,vigente` |
| `vehiculos.csv` | `patente,condicion` |
| `arriendos.csv` | `numArriendo,fecha,dias,precioDia,cantCuotas,cedula,patente` |
| `cuotas.csv` | `numArriendo,numCuota,valorCuota,pagada` |

Al iniciar, el repositorio carga clientes y vehículos, vincula los arriendos por cédula y patente, y asocia las cuotas por número de arriendo. Cada cuota recupera su estado de pago del CSV. Si la lista de vehículos queda vacía, el inicio crea tres vehículos de demostración. El registro de un arriendo guarda el cambio de condición del vehículo. Al pagar una cuota, se reescriben los CSV de arriendos y cuotas.

> Los datos de clientes, vehículos, arriendos y pagos incluidos en este repositorio fueron generados con fines de demostración y pruebas. No pretenden representar información de personas reales. Cualquier coincidencia es involuntaria.

## Requisitos, compilación y ejecución

Usa un JDK 17 o posterior, Apache Maven y un entorno gráfico de escritorio. Desde la raíz del repositorio, ejecuta:

```sh
mvn package
java -cp target/classes cl.unab.carrent.Main
```

Maven copia los recursos a `target/classes`, incluido el WAV que se carga desde el classpath. Inicia el programa desde la raíz para que encuentre la carpeta `data/` del proyecto.

## Pruebas y validación

El repositorio no contiene una suite de pruebas automatizadas. Se realizó pruebas manuales satisfactorias de registro de clientes, validaciones, arriendos, pagos, interacción con las ventanas y recuperación de datos después de reiniciar la aplicación. Quedaron casos del checklist sin ejecutar.

## Metodología de desarrollo

Yo, Felipe Viera Klein, dirigí el desarrollo y definí los requisitos, las restricciones técnicas, la arquitectura y el alcance. Desarrollé principalmente el diseño inicial, la estructura, el modelo de dominio, la lógica de negocio y la interfaz, con ChatGPT como apoyo para consultas técnicas y aprendizaje.

OpenAI Codex se incorporó en la etapa final y contribuyó a la revisión de validaciones, las pruebas técnicas, la adaptación gráfica del menú y la documentación. Se verificó manualmente los flujos de interfaz, las operaciones del negocio y la persistencia.

## Conceptos técnicos demostrados

- Programación orientada a objetos mediante encapsulación, herencia y composición.
- Programación dirigida por eventos con escuchas de Swing y diálogos modales.
- Reconstrucción de relaciones entre objetos desde archivos de texto.
- Validación de entradas, reglas de negocio y manejo de errores de E/S.
- Dibujo personalizado con `Graphics2D`, animación con un temporizador de Swing y reproducción con Java Sound.

## Alcance y limitaciones

La aplicación está pensada para uso local. El guardado reescribe archivos por separado y carece de transacciones entre CSV. Los pagos se registran como cambios de estado y no procesan dinero. El flujo actual tampoco incluye autenticación, devolución de vehículos ni un formulario para administrar el inventario.

## Créditos y recursos de terceros

La música del menú principal es **A Synthetic Device**, compuesta por **Reed (Damage / TRSI)** en **2002**, originalmente en formato **FastTracker II (XM)**. Se incorporó como homenaje a la estética musical de la demoscene. Los derechos de la obra pertenecen a sus respectivos titulares.

[Fuente: Mod Sample Master](https://modsamplemaster.org/module.php?md5=75d486979ab2f30675e11d75d843921d) · [Fuente complementaria: Demozoo](https://demozoo.org/music/105646/)

## Autor

**Felipe Viera Klein** · Universidad Andrés Bello (UNAB) · [GitHub](https://github.com/fvierak) · [LinkedIn](https://www.linkedin.com/in/felipevk/)
