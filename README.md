# FIT3077 - Ticket to Ride (London)

A Java/Swing implementation of the Ticket to Ride board game (London variant) built as part of the FIT3077 Software Architecture and Design unit at Monash University.

**Team - MA_Friday04PM_06**
| Name | Student ID | Branch |
|------|-----------|--------|
| Lim Lay Ean | 33590478 | `dev-LayEan` |
| Look Wing Yan | 33590591 | `dev-Wing-Yan` |
| Lee Hao Yang | 34393862 | `dev/haoyang` |

---

## Repository Structure

```
project/
  src/
    game/                         # Main application source code
      TicketToRide.java           # Application entry point
      actions/                    # Game action classes (claim route, draw card, etc.)
      actors/                     # Player and player-listener classes
      board/                      # Board map, cities, routes, and scoring
      bonus/                      # End-game bonus scoring strategies
      cards/                      # Train car and destination ticket card classes
      decks/                      # Deck, face-up display, and discard pile logic
      enums/                      # Shared enumerations (card colour, train colour)
      factory/                    # Game factory classes (London, Demo)
      game/                       # Core game loop, controller, and turn manager
      ui/                         # All Swing UI panels, frames, and image assets
      Project.jar                 # Executable JAR file (compiled application)
    prototypes/                   # Individual prototype work from Sprint 1
      Lee Hao Yang 34393862/
      Lim Lay Ean 33590478/
      Look Wing Yan 33590591/
  docs/
    class diagram/                # Class diagram PNGs (v1-v4)
    domain model/                 # Domain model PDFs (v1-v7)
    sequence model/               # Sequence diagram PNGs (claim route, end game)
    FIT3077-Sprint 1-Design(...).pdf
  out/                            # Compiled .class files (generated, not committed)
  .gitignore
  Project.iml                     # IntelliJ IDEA module file
  README.md
```

---

## Running the Application

**Quickest way - Run the Executable JAR:**
```bash
# From project root directory:
java -jar src/game/Project.jar

# Or from src/game/ directory:
java -jar Project.jar
```

**Building from source (IntelliJ IDEA):**
1. Open the root `project/` folder as an existing project.
2. Ensure the SDK is set to JDK 17 or later (`File -> Project Structure -> SDK`).
3. Run `src/game/TicketToRide.java` (right-click -> Run).

**Compiling from command line:**
```bash
javac -d out/production/Project -sourcepath src src/game/TicketToRide.java
java -cp out/production/Project game.TicketToRide
```

**Requirements:** JDK 17+

---

## Design Documentation

All design artefacts live under `docs/`:

| Artefact | Location | Versions |
|----------|----------|---------|
| Class diagrams | `docs/class diagram/` | v1 - v4 |
| Domain models | `docs/domain model/` | v1 - v7 |
| Sequence diagrams | `docs/sequence model/` | Claim Route (x7), End Game (x3) |
| Sprint 1 design doc | `docs/` | PDF |

---

## Development Process

**Source Code:** All source code required to build and run the application is available in `src/game/`.

**Version History:** The Git commit history shows how the project has progressed over multiple days with multiple commits per developer. Each commit includes meaningful messages describing the work being performed (e.g., package refactoring, feature additions, design updates).

**Branching Strategy:** Feature work is developed on individual developer branches (`dev-LayEan`, `dev-Wing-Yan`, `dev/haoyang`) and integrated into `main` via merge commits after review. The `main` branch always represents the latest integrated, working version of the game.

**No Binary Files:** The repository contains only the required executable JAR (`Project.jar`) as specified in submission instructions. Compiled class files in `out/` are generated during build and not committed.
