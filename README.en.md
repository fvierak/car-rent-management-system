[Español](README.md) | **English**

# Car Rent

![Java 17](https://img.shields.io/badge/Java-17-ED8B00)
![Swing](https://img.shields.io/badge/GUI-Swing-276DC3)
![Apache Maven](https://img.shields.io/badge/Build-Apache_Maven-C71A36)
![CSV](https://img.shields.io/badge/Data-CSV-2E7D32)

Car Rent is a desktop application built as an academic project at Universidad Andrés Bello. It supports customer registration, vehicle rentals with installment plans, and payment recording through a Swing interface. Data is stored in local CSV files and restored when the application restarts.

## Screenshots

### Main menu

![Main menu with shortcuts for customers, rentals, and payments, plus audio controls](docs/screenshots/main-menu.png)

### Customer registration

![Customer registration form with ID, name, and active status fields](docs/screenshots/customer-registration.png)

### Vehicle rental

![Rental form with customer and vehicle selection and a table of generated installments](docs/screenshots/vehicle-rental.png)

### Installment payment

![Payment window with rentals by customer and an installment table](docs/screenshots/installment-payment.png)

## Features

- **Customers.** Records a customer ID, name, and active status. The form rejects duplicate IDs and blank names. The ID format accepts 7 or 8 digits followed by a hyphen and a digit or K. Validation checks the format.
- **Rentals.** Requires an active customer and an available vehicle (`D`). It validates a calendar date in day-month-year format and requires positive integers for rental days and the daily rate. It calculates the total as days multiplied by the daily rate, assigns the next number after the highest loaded ID, and marks the vehicle as rented (`A`).
- **Installments and payments.** Generates 1 to 6 unpaid installments. It distributes the integer remainder across the first installments to preserve the total. Users can pay the first installment from the rental form or select an unpaid installment in the payment window. The model rejects a second payment for the same installment. The payment window filters rentals by customer and clears its table when the selection changes.
- **Main menu.** Provides access to all three workflows, a retro driving animation drawn in Java 2D with a road in perspective, and looping WAV audio with volume and mute controls. Opening a dialog temporarily lowers the volume and pauses the animation.

## Technology stack

- **Java 17** as the compilation target and **Apache Maven** for building and packaging.
- **Swing** and **AWT/Java 2D** for the interface, rendering, and events.
- **Java Sound** for WAV playback and **Java NIO** for reading and writing CSV.
- Application features use JDK libraries. The POM declares no application dependencies.

## Architecture and directory structure

`cl.unab.carrent.Main` starts the application on the Swing event dispatch thread, loads the lists once, and passes them to `MainView`. The forms share these collections and handle events by calling the model and `CsvRepository` directly. The model holds the rental and installment rules, while the repository translates between objects and CSV rows.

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

## Domain model

| Class | Responsibility |
| --- | --- |
| `Cliente` | Customer ID, name, active status, and basic field validation. |
| `Vehiculo` | Nonblank license plate and available or rented status. |
| `Arriendo` | Number, date, duration, customer and vehicle references, eligibility, and total calculation. |
| `ArriendoCuota` | Extends `Arriendo`, stores the daily rate, and generates and maintains the installment list. |
| `CuotaArriendo` | Number, amount, payment status, and reference to its parent rental. |

## UML class diagram

The diagram shows inheritance, references to shared customer and vehicle objects, installment composition, and the main UI and persistence dependencies. Each successful rental registration generates 1 to 6 installments. The collection can also be empty before registration or hold the installments restored from CSV.

![Car Rent UML class diagram](docs/class-diagram.png)

[Mermaid source](docs/class-diagram.mmd) · [Mermaid Live Editor](https://mermaid.live/)

## Data persistence

`CsvRepository` resolves `data/` relative to the working directory. It writes complete UTF-8 files with headers and comma-separated fields.

| File | Columns in order |
| --- | --- |
| `clientes.csv` | `cedula,nombre,vigente` |
| `vehiculos.csv` | `patente,condicion` |
| `arriendos.csv` | `numArriendo,fecha,dias,precioDia,cantCuotas,cedula,patente` |
| `cuotas.csv` | `numArriendo,numCuota,valorCuota,pagada` |

At startup, the repository loads customers and vehicles, links rentals by customer ID and license plate, and associates installments by rental number. Each installment restores its payment status from CSV. If the vehicle list is empty, startup creates three demo vehicles. Registering a rental saves the new vehicle status. Recording a payment rewrites the rental and installment CSV files.

> Customer, vehicle, rental, and payment records included in this repository were generated for demonstration and testing purposes. They are not intended to represent real individuals. Any resemblance is coincidental.

## Requirements, build, and run

Use JDK 17 or later, Apache Maven, and a graphical desktop environment. From the repository root, run:

```sh
mvn package
java -cp target/classes cl.unab.carrent.Main
```

Maven copies resources to `target/classes`, including the WAV file loaded from the classpath. Run the application from the repository root so it finds the project's `data/` folder.

## Testing and validation

The repository contains no automated test suite. I successfully tested customer registration, validation, rentals, payments, window interactions, and data recovery after an application restart. Some checklist cases were left untested.

## Development Methodology

I, Felipe Viera Klein, led development and defined the requirements, technical constraints, architecture, and scope. I carried out most of the initial design, project structure, domain modeling, business logic, and interface development, using ChatGPT for technical questions, and learning.

OpenAI Codex joined in the final stage and contributed to validation review, technical checks, the main menu graphics update, and documentation. I manually verified the UI workflows, business operations, and data persistence.

## Technical concepts demonstrated

- Object-oriented programming through encapsulation, inheritance, and composition.
- Event-driven programming with Swing listeners and modal dialogs.
- Rebuilding object relationships from text files.
- Input validation, business rules, and I/O error handling.
- Custom rendering with `Graphics2D`, animation with a Swing timer, and playback with Java Sound.

## Scope and limitations

The application is designed for local use. Saving rewrites individual files and provides no transactions across CSV files. Recording a payment updates its status and does not process money. The current workflow also lacks authentication, vehicle returns, and an inventory management form.

## Credits and Third-Party Resources

The main menu music is **A Synthetic Device**, composed by **Reed (Damage / TRSI)** in **2002**, originally in **FastTracker II (XM)** format. It was included as a tribute to the musical aesthetic of the demoscene. Rights to the composition belong to their respective holders.

[Source: Mod Sample Master](https://modsamplemaster.org/module.php?md5=75d486979ab2f30675e11d75d843921d) · [Additional source: Demozoo](https://demozoo.org/music/105646/)

## Author

**Felipe Viera Klein** · Universidad Andrés Bello (UNAB) · [GitHub](https://github.com/fvierak) · [LinkedIn](https://www.linkedin.com/in/felipevk/)
