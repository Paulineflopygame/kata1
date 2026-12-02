# Kata 1 — IntelliJ IDEA & Git

Práctica de Ingeniería de Software 2 (IS2) del Grado en Ingeniería Informática de la Universidad de Las Palmas de Gran Canaria (ULPGC).

El objetivo de esta kata es familiarizarse con IntelliJ IDEA y el flujo de trabajo de Git y GitHub mediante la implementación de tres microproyectos Java de complejidad equivalente.

## Technologies

- Java 21
- Maven
- IntelliJ IDEA
- Git & GitHub

## Iterations

| Iteration | Class | Description |
|---|---|---|
| [Iteration 1](https://github.com/Paulineflopygame/kata1/tree/d6c9da5c3d7415cde2cbd29c66ee334eb2fbf9d2) | `Student` | Determines whether a student has passed. |
| [Iteration 2](https://github.com/Paulineflopygame/kata1/tree/523b3a7d29c94cfaba5af14ae04f032a91c98e06) | `Employee` | Calculates an employee's salary. |
| [Iteration 3](https://github.com/Paulineflopygame/kata1/tree/ea9231b6df12b997d92c7e375ceeaeddef08479f) | `Product` | Calculates a product's discount amount. |

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Paulineflopygame/kata1.git
cd kata1
```

Compile and run:

```bash
mvn clean compile
java -cp target/classes software.ulpgc.Main
```

Alternatively, open the project in IntelliJ IDEA and run `Main.java`.

## Project Structure

```text
kata1/
├── src/main/java/software/ulpgc/
│   ├── Main.java
│   └── Product.java
├── pom.xml
├── .gitignore
├── LICENSE
└── README.md
```

## Git Workflow

- `main`: stable and final version.
- `develop`: development and implementation of each iteration.

Previous iterations remain accessible through the commit history.

## Verification

The project can be verified through console execution, IntelliJ IDEA's debugger and compilation from a clean clone of the repository.

## Video

[Watch the explanatory video on YouTube](https://youtu.be/MU2JQdq3dXw)
