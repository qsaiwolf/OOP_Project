# OOP_Project

A Java Object-Oriented Programming (OOP) NetBeans project that models a computer system and its core hardware components (`CPU`, `RAM`, and `Storage`) with an interactive console menu.

## Student Information

| Field | Details |
| :--- | :--- |
| **Student Name (AR)** | قصي معمر الديب |
| **Student Name (EN)** | Qsai Deeb |
| **Student ID** | `241202` |
| **Repository** | [qsaiwolf/OOP_Project](https://github.com/qsaiwolf/OOP_Project) |

## Project Structure

- [`src/OOP_Project/OOP_Project.java`](src/OOP_Project/OOP_Project.java) — Entry point (`main`) and interactive CLI menu for building and inspecting a computer.
- [`src/OOP_Project/Computer.java`](src/OOP_Project/Computer.java) — Represents the computer system, combining `CPU`, `RAM`, and `Storage`, along with power state management.
- [`src/OOP_Project/CPU.java`](src/OOP_Project/CPU.java) — Models CPU specifications (model, cores, clock speed) and registers (`accumulatorRegister`, `programCounter`).
- [`src/OOP_Project/RAM.java`](src/OOP_Project/RAM.java) — Models RAM total capacity, used memory, and free memory display.
- [`src/OOP_Project/Storage.java`](src/OOP_Project/Storage.java) — Models storage model, total capacity, and available storage calculation.

## UML Class Diagram

![UML Class Diagram](uml-class-diagram.png)

## How to Run

### NetBeans
1. Open the project folder in **Apache NetBeans**.
2. Run the project (**F6**) to launch `OOP_Project.main()`.

### Command Line
```bash
javac -d build/classes src/OOP_Project/*.java
java -cp build/classes OOP_Project.OOP_Project
```
