# FIT3077 – Ticket to Ride (London)

A Java / Swing implementation of the *Ticket to Ride: London* board game, built for
the **FIT3077 – Software Engineering: Architecture and Design** unit at Monash University.

This repository contains my **individual Sprint 3** submission, which focuses on
refactoring the Sprint 2 codebase and adding extensions to it.

| |                                                                                 |
|----------------|---------------------------------------------------------------------------------|
| **Name**       | Lee Hao Yang                                                                    |
| **Student ID** | 34393862                                                                        |
| **Sprint**     | Sprint 3 (individual)                                                           |
| **Code branch**| `main` - all source code for this sprint lives on the `main` branch             |
| **Documentation** | [`docs/sprint3/`](docs/sprint3) — refactoring diagrams and the full updated UML |

---

## Repository Structure

```
hlee0163/
├── pom.xml                       # Maven build file (builds the runnable jar)
├── Project.iml                   # IntelliJ IDEA module file
├── README.md
├── src/
│   ├── game/                     # ── Application source code (this sprint) ──
│   │   ├── TicketToRide.java     # Application entry point (main class)
│   │   ├── Project.jar           # Pre-built, self-contained runnable jar
│   │   ├── META-INF/             # Jar manifest (Main-Class: TicketToRide)
│   │   ├── actions/              # Game actions (claim route, draw card, …)
│   │   ├── actors/               # Player and player-listener classes
│   │   ├── board/                # Board map, cities, routes, connections, parsing
│   │   ├── bonus/                # End-game bonus scoring strategies
│   │   ├── cards/                # Train-car and destination-ticket cards
│   │   ├── common/               # Shared helpers (e.g. Result)
│   │   ├── decks/                # Decks, face-up display, discard pile
│   │   ├── enums/                # Shared enums (card colour, train colour)
│   │   ├── factory/              # Game factory + map/player configuration
│   │   ├── game/                 # Core game loop, controller, turn manager
│   │   ├── log/                  # Action log
│   │   ├── maps/                 # Map definitions (london.json, demo.json)
│   │   └── ui/                   # All Swing panels, frames, renderers, assets
│   └── prototypes/               # Sprint 1 individual prototypes (archived)
├── docs/
│   └── sprint3/                  # ── Sprint 3 diagrams & docs ──
│       ├── full updated uml.pdf  # Full updated UML class diagram
│       ├── req 1 final.png       # Refactoring requirement diagrams (before/after)
│       ├── req 2 final.png
│       ├── req 3 final.png
│       ├── god class refactor v2.png
│       ├── feature envy refactor v2.png
│       └── message chains refactor v2.png
├── out/                          # IntelliJ compiled output (generated, ignored)
└── target/                       # Maven build output (generated, ignored)
```

> Earlier-sprint artefacts (class diagrams, domain models, sequence diagrams from
> Sprints 1–2) remain under `docs/` for reference. The **Sprint 3** deliverables are
> all in [`docs/sprint3/`](docs/sprint3).

---

## Platform & Requirements

- **Language / Runtime:** Java **21 or newer** (the project is compiled to Java 21 bytecode).
- **Build tool:** Apache Maven 3.6+ (only needed if you build from source).
- **Operating system:** Cross-platform - runs anywhere a JDK 21 runtime is available
  (Windows, macOS, Linux). Developed and tested on **Windows 11** with OpenJDK 21+.
- **Dependencies:** [`org.json`](https://mvnrepository.com/artifact/org.json/json) for
  map parsing. This is **bundled inside `Project.jar`**, so the jar runs standalone with
  no extra setup.

Check your Java version with:

```bash
java -version    # must report 21 or higher
```

---

## How to Run

### Option 1 – Run the pre-built jar (quickest)

`Project.jar` is a self-contained ("fat") jar, so no classpath setup is required:

```bash
# From the repository root:
java -jar src/game/Project.jar
```

### Option 2 – Build from source with Maven

```bash
# From the repository root:
mvn clean package

# Maven produces a runnable jar at target/Project.jar
java -jar target/Project.jar
```

### Option 3 – Run from IntelliJ IDEA

Open the project, let IntelliJ import the Maven `pom.xml`, then run the `main` method in
**`src/game/TicketToRide.java`**.

### How to play

1. On the start screen, choose a **map** (London or Demo) and add **2–5 players**, each
   with a unique name and train colour, then click **Start Game**.
2. On your turn you can **draw train-car cards** (from the deck or the face-up display),
   **claim a route** by clicking it and spending matching cards, or **draw destination
   tickets**.
3. Use **View Log** to review past actions. The game ends and shows final scores once a
   player runs low on trains.

---