# Flappy Bird

A desktop implementation of Flappy Bird built with Java Swing, featuring custom game logic, collision detection, keyboard input handling, custom UI components, and SQLite-based score persistence through JDBC.

## Technologies

- Java
- Java Swing
- JDBC
- SQLite
- Object-Oriented Programming

## Project Structure

````text
src/a# Flappy Bird

A desktop implementation of the classic Flappy Bird gameplay experience built from scratch in Java using Swing. The project features custom game logic, real-time rendering, keyboard input handling, collision detection, custom UI components, and persistent score storage using SQLite and JDBC.

## Features

- Flappy Bird-style gameplay
- Gravity-based bird movement
- Keyboard-controlled jumping
- Continuously moving pipes
- Procedural pipe generation
- Real-time collision detection
- Score tracking
- Game-over and restart functionality
- Animated bird rotation based on vertical velocity
- Custom main menu and UI components
- Persistent score and game-duration tracking
- SQLite database integration through JDBC
- Modular package-based architecture

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Core application and game logic |
| Java Swing | Desktop GUI and rendering |
| JDBC | Database connectivity |
| SQLite | Local score persistence |
| VS Code | Development environment |

## Architecture

The application is organized into separate packages according to their responsibilities:

```text
src/
├── assets/
│   ├── fonts/
│   └── images/
├── database/
│   └── DatabaseManager.java
├── entities/
│   ├── Bird.java
│   └── Pipe.java
├── game/
│   ├── GamePanel.java
│   └── GameState.java
├── input/
│   └── InputHandler.java
├── logic/
│   └── GameLogic.java
├── main/
│   └── App.java
└── ui/
    ├── MenuRenderer.java
    ├── TextShapeButton.java
    └── UIButton.java
├── assets/
├── database/
├── entities/
├── game/
├── input/
├── logic/
├── main/
└── ui/
````
