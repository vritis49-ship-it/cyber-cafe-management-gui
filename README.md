# Cyber Café Management System (GUI)

A desktop application with a Graphical User Interface (GUI) designed to streamline daily cyber café operations, including computer session tracking, food ordering, and service management. Built using Object-Oriented Programming (OOP) principles and a clean MVC-style layered architecture.

## Key Features
- **Interactive GUI (`CafeView`):** User-friendly graphical interface for managing café workflows smoothly.
- **Computer Session Tracking (`ComputerSession`):** Start, track, and manage active customer computer sessions.
- **Food & Refreshment Orders (`FoodOrder`):** Handle customer food orders alongside active workstation sessions.
- **Modular Layered Architecture:** Clean separation of concerns across View (`CafeView`), Controller (`CafeController`), Service (`CafeService`), and Management (`CafeManager`) layers.

## Tech Stack & Architecture
- **Language:** Java
- **Architecture:** Model-View-Controller (MVC) / Layered Design
- **Design Tools:** UML Class Diagrams (Draw.io)

## Project Structure
- `CafeView.java` – Graphical user interface components and user interaction handling
- `CafeController.java` – Connects UI events to backend business logic
- `CafeService.java` & `CafeManager.java` – Core operational logic and state management
- `ComputerSession.java` & `FoodOrder.java` – Domain models for sessions and orders

## Screenshots
<img width="742" height="603" alt="Screenshot 2026-12-26 145737" src="https://github.com/user-attachments/assets/758d8e1c-9a11-4807-8967-6f914584ba97" />
<img width="308" height="377" alt="Screenshot 2026-12-26 145758" src="https://github.com/user-attachments/assets/7c71ce78-fd13-4dac-8606-0c09577cc591" />

## How to Run
1. Clone this repository.
2. Open the project folder in your IDE (VS Code / IntelliJ IDEA / Eclipse).
3. Compile and run the main entry file to launch the GUI.
