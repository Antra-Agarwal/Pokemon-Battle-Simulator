<h1 align="center">⚔️ Pokémon Battle Simulator</h1>

<p align="center">
  <strong>A Java console application that simulates Pokémon battles using Object-Oriented Programming principles.</strong>
</p>

<p align="center">
Developed to demonstrate abstraction, encapsulation, inheritance, polymorphism, package organization, and modular software design through an interactive battle simulation.
</p>

<p align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![OOP](https://img.shields.io/badge/Object--Oriented-Programming-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

</p>

---

# 📖 Overview

Pokémon Battle Simulator is a menu-driven Java console application where users can create trainers, build Pokémon teams, and simulate battles based on Pokémon elemental types and battle statistics.

The project focuses on applying **core Object-Oriented Programming concepts** in a practical setting while maintaining a clean package structure and modular code organization.

Instead of being a simple collection of Java classes, the application models relationships between trainers and Pokémon, making it a good demonstration of Java programming fundamentals.

---

# ✨ Features

### 👤 Trainer Management
- Create multiple Pokémon trainers
- Maintain individual trainer information
- Organize Pokémon belonging to each trainer

### 🐉 Pokémon Management
- Add Pokémon to trainers
- Support multiple Pokémon species
- Store Pokémon attributes and elemental types

### ⚔️ Battle Simulation
- Simulate trainer vs trainer battles
- Compare Pokémon using battle logic
- Determine winners based on elemental advantages and health

### 🔥 Type-Based Mechanics
- Fire
- Water
- Grass
- Electric

### 📋 Interactive Console Interface
- Simple menu-driven navigation
- Easy-to-use terminal interface
- Clean user interaction

---

# 🧠 Object-Oriented Programming Concepts

This project demonstrates the practical implementation of several Java OOP concepts.

| Concept | Implementation |
|----------|----------------|
| **Encapsulation** | Protecting Pokémon and Trainer data using classes |
| **Abstraction** | Generic Pokémon behavior defined through base classes/interfaces |
| **Inheritance** | Individual Pokémon inherit common functionality |
| **Polymorphism** | Different Pokémon behave differently while sharing a common interface |
| **Method Overriding** | Species-specific implementations |
| **Constructors** | Object initialization |
| **Packages** | Logical separation of application modules |

---

# 🏗️ Project Architecture

```text
Pokemon-Battle-Simulator
│
├── oak
│   └── OakJournal.java
│
├── pokemon
│   ├── Pokemon.java
│   ├── Fire.java
│   ├── Water.java
│   ├── Grass.java
│   ├── Electric.java
│   ├── Pikachu.java
│   ├── Charmander.java
│   ├── Squirtle.java
│   ├── Bulbasaur.java
│   ├── Chikorita.java
│   ├── Psyduck.java
│   ├── Greninja.java
│   └── Vulpix.java
│
└── Trainer
    └── Trainer.java
```

---

# ⚔️ Battle System

The simulator determines battle outcomes using Pokémon elemental relationships.

| Type | Strong Against |
|------|----------------|
| 🔥 Fire | 🌿 Grass |
| 🌿 Grass | 💧 Water |
| 💧 Water | 🔥 Fire |
| ⚡ Electric | Standard damage |

If no elemental advantage exists, the Pokémon with the higher health wins the battle.

---

# 📸 Application Walkthrough

## Main Menu

The application starts with an interactive console menu.

<p align="center">
<img src="assets/home-menu.png" width="650">
</p>

---

## Create Trainer

Register a new Pokémon trainer.

<p align="center">
<img src="assets/add-trainer.png" width="650">
</p>

---

## Add Pokémon

Assign Pokémon to the selected trainer.

<p align="center">
<img src="assets/add-pokemon.png" width="650">
</p>

---

## Battle Simulation

Run a showdown between trainers.

<p align="center">
<img src="assets/battle.png" width="650">
</p>

---

## Exit

Exit the simulator safely.

<p align="center">
<img src="assets/exit.png" width="650">
</p>

---

# 🚀 Getting Started

## Clone the Repository

```bash
git clone https://github.com/Antra-Agarwal/Pokemon-Battle-Simulator.git
```

## Navigate into the Project

```bash
cd Pokemon-Battle-Simulator
```

## Compile

```bash
javac pokemon/*.java Trainer/*.java oak/*.java
```

## Run

```bash
java oak.OakJournal
```

---

# 💻 Technologies Used

- Java
- Object-Oriented Programming
- Java Packages
- Console I/O

---

# 📂 Repository Structure

```
Pokemon-Battle-Simulator
│
├── assets/
├── oak/
├── pokemon/
├── Trainer/
├── README.md
├── LICENSE
└── .gitignore
```

---

# 🔮 Possible Enhancements

- Additional Pokémon species
- More elemental types
- Special moves and abilities
- Pokémon evolution
- Experience and leveling system
- Save and load game progress
- Graphical User Interface using JavaFX or Swing
- Multiplayer battles

---

# 🎯 Learning Outcomes

This project provided hands-on experience with:

- Designing modular Java applications
- Applying Object-Oriented Programming principles
- Working with packages and class hierarchies
- Building interactive console applications
- Structuring medium-sized Java projects

---

# 👩‍💻 Author

**Antra Agarwal**

B.Tech Computer Science Engineering

---

<p align="center">
If you found this project useful, consider giving it a ⭐ on GitHub.
</p>