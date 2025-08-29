# Parking Lot — Low-Level Design (LLD)

A clean, modular, and thoughtfully designed implementation of a Parking Lot system in Java, collaboratively created by SGN team members.

This repository demonstrates Low-Level Design practices including clear architecture, SOLID principles, and extensibility.

---

## Table of Contents

- [Overview](#overview)  
- [Architecture & Organization](#architecture--organization)  
- [Getting Started](#getting-started)  
- [Design Highlights](#design-highlights)  
- [Extending / Contributing](#extending--contributing)  
- [License](#license)

---

## Overview

This project models a real-world parking lot system with different vehicle types, parking slots, and integrated ticketing. The design prioritizes:

- Separation of concerns (entities, configuration, strategies)  
- Extensible logic for allocation, pricing, and rules  
- Maintainable and testable architecture following OOP & SOLID

---

## Architecture & Organization

| Component / Package      | Responsibility                                                        |
|--------------------------|------------------------------------------------------------------------|
| `config`                 | Handles configuration and builders for parking system initialization    |
| `entities`               | Defines core models: `Vehicle`, `Slot`, `Ticket`, etc.                  |
| `strategy`               | Strategy interfaces for slot allocation, fee calculation, and policies  |
| `ParkingClient.java`     | Command-line entry point to interact with the parking system           |

The design adheres to **Single Responsibility**, **Open/Closed**, and **Dependency Inversion** principles, applying **Strategy** and **Builder** design patterns. Architecture diagram - https://excalidraw.com/#json=SFKYmUSFMnKKQm2jvN9Ul,4PmVUn9zvYsE3_bfKvDeFw


---

## Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/prakhar-1/parking_lot.git
   cd parking_lot
   ```

2. **Build the project (with Maven):**
   ```bash
   mvn clean package
   ```
   Or compile manually:
   ```bash
   javac -d out src/**/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp out ParkingClient
   ```
   Follow prompts to configure lot size, vehicle types, and simulate parking operations.

---

## Design Highlights

- **Strategy Pattern**: Abstracts allocation, pricing, and ticketing logic for flexibility.
- **Builder Pattern**: Ensures safe and validated lot initialization.
- **Modularity & Testability**: Components like `SlotAllocator`, `FeeCalculator`, and `TicketManager` are independent and easily unit-testable.
- **Extensible Structure**: Clear package separation makes it easy to add features like EV slots, dynamic pricing, or a GUI.

---

## Extending / Contributing

To enhance the project:

- **Add new allocation strategies**: Implement a new strategy and register in config.
- **Implement dynamic pricing**: Support time-based or subscription-based fee models.
- **Add vehicle types**: E.g., EV charging spots or oversized vehicle slots.
- **UI improvements**: Replace CLI with GUI or web UI layers.
- **Testing**: Add unit tests for core components to ensure behavior correctness.

Contributions are welcome! Feel free to open issues or submit pull requests.

---

## License

This project is licensed under the **MIT License**. Refer to the [LICENSE](LICENSE) file for details.
