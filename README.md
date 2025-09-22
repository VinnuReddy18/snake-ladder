# Snake and Ladders Game

A comprehensive implementation of the classic Snake and Ladders board game in Java, following SOLID principles and clean code practices.

## Project Structure

```
snake-ladder/
├── src/
│   └── com/
│       └── snakeladder/
│           ├── model/           # Game entities and data models
│           ├── service/         # Business logic and game rules
│           ├── controller/      # Game flow control
│           ├── view/           # User interface
│           └── util/           # Utility classes
├── docs/
│   └── uml/                    # UML diagrams
├── README.md
└── pom.xml                     # Maven configuration
```

## Features

- **Object-Oriented Design**: Clean separation of concerns with proper encapsulation
- **SOLID Principles**: Follows all five SOLID principles for maintainable code
- **Extensible Architecture**: Easy to add new features like different board sizes, multiple dice, etc.
- **Input Validation**: Robust error handling and input validation
- **Console Interface**: Clean text-based user interface

## SOLID Principles Implementation

### 1. Single Responsibility Principle (SRP)
- Each class has a single, well-defined responsibility
- `Player` manages player data only
- `Board` handles board-related operations only
- `GameService` manages game logic only

### 2. Open/Closed Principle (OCP)
- Classes are open for extension but closed for modification
- New special cells can be added without modifying existing code
- Different dice types can be implemented through interfaces

### 3. Liskov Substitution Principle (LSP)
- Derived classes can be substituted for their base classes
- `Snake` and `Ladder` both extend `SpecialCell` seamlessly

### 4. Interface Segregation Principle (ISP)
- Interfaces are focused and specific
- `Dice` interface only contains dice-related methods
- `GameDisplay` interface only contains display methods

### 5. Dependency Inversion Principle (DIP)
- High-level modules don't depend on low-level modules
- Both depend on abstractions (interfaces)
- Dependencies are injected rather than created


## Game Rules

1. Players take turns rolling a dice (1-6)
2. Move forward by the number shown on dice
3. **Ladders**: Climb up when you land on the bottom of a ladder
4. **Snakes**: Slide down when you land on the head of a snake
5. **Winning**: First player to reach or exceed position 100 wins
6. **Exact Landing**: Must land exactly on 100 to win (optional rule)

## Default Board Configuration

### Ladders (Bottom → Top)
- 1 → 38, 4 → 14, 9 → 31, 21 → 42, 28 → 84, 51 → 67, 72 → 91, 80 → 99

### Snakes (Head → Tail)
- 17 → 7, 54 → 34, 62 → 19, 64 → 60, 87 → 36, 93 → 73, 95 → 75, 98 → 79

## Architecture Highlights

- **Model-View-Controller (MVC)** pattern for clean separation
- **Strategy Pattern** for different dice implementations
- **Observer Pattern** for game state notifications
- **Factory Pattern** for creating game components
- **Command Pattern** for player actions

# UML Diagrams for Snake and Ladders Game

## Class Diagram

```mermaid
classDiagram
    class Player {
        -String name
        -int position
        -int playerId
        +Player(String name, int playerId)
        +String getName()
        +int getPosition()
        +void setPosition(int position)
        +int getPlayerId()
        +void move(int steps)
        +boolean hasWon(int winningPosition)
        +String toString()
        +boolean equals(Object obj)
        +int hashCode()
    }

    class SpecialCell {
        <<abstract>>
        #int start
        #int end
        +SpecialCell(int start, int end)
        +int getStart()
        +int getEnd()
        +abstract int processMove(int currentPosition)
        +abstract String getDescription()
        +boolean equals(Object obj)
        +int hashCode()
    }

    class Ladder {
        +Ladder(int bottom, int top)
        +int processMove(int currentPosition)
        +String getDescription()
        +int getBottom()
        +int getTop()
        +String toString()
    }

    class Snake {
        +Snake(int head, int tail)
        +int processMove(int currentPosition)
        +String getDescription()
        +int getHead()
        +int getTail()
        +String toString()
    }

    class Board {
        -int size
        -Map~Integer, SpecialCell~ specialCells
        +Board(int size)
        +void addSpecialCell(SpecialCell cell)
        +int processPosition(int position)
        +SpecialCell getSpecialCell(int position)
        +boolean hasSpecialCell(int position)
        +int getSize()
        +boolean isValidPosition(int position)
        +List~SpecialCell~ getAllSpecialCells()
        +Map~Integer, SpecialCell~ getSpecialCellsMap()
        +String toString()
    }

    class Dice {
        <<interface>>
        +int roll()
        +int getMaxValue()
        +int getMinValue()
    }

    class StandardDice {
        -Random random
        -int minValue
        -int maxValue
        +StandardDice()
        +StandardDice(Random random, int minValue, int maxValue)
        +int roll()
        +int getMaxValue()
        +int getMinValue()
        +String toString()
    }

    class GameDisplay {
        <<interface>>
        +void displayGameState()
        +void displayMessage(String message)
        +void displayPlayer(Player player)
        +void displayWinner(Player winner)
        +void displayDiceRoll(Player player, int rollValue)
        +void displaySpecialCellInteraction(Player player, String description, int oldPosition, int newPosition)
    }

    class ConsoleGameDisplay {
        +void displayGameState()
        +void displayMessage(String message)
        +void displayPlayer(Player player)
        +void displayWinner(Player winner)
        +void displayDiceRoll(Player player, int rollValue)
        +void displaySpecialCellInteraction(Player player, String description, int oldPosition, int newPosition)
        +void displayTurnStart(Player player)
        +void displayMovement(Player player, int oldPosition, int newPosition)
        +void displayGameIntro()
        +void displayBoardInfo()
        -String getDiceEmoji(int value)
    }

    class GameService {
        -Board board
        -List~Player~ players
        -Dice dice
        -GameDisplay display
        -int currentPlayerIndex
        -boolean gameFinished
        -Player winner
        +GameService(Board board, List~Player~ players, Dice dice, GameDisplay display)
        +boolean playTurn()
        -int calculateNewPosition(Player player, int diceRoll)
        -void processSpecialCells(Player player)
        -boolean checkWinCondition(Player player)
        -void nextPlayer()
        +Player getCurrentPlayer()
        +boolean isGameFinished()
        +Player getWinner()
        +List~Player~ getPlayers()
        +Board getBoard()
        +void displayCurrentGameState()
        +void resetGame()
    }

    class BoardFactory {
        <<utility>>
        +static Board createStandardBoard()
        +static Board createSimpleBoard()
        +static Board createCustomBoard(int size)
        +static Board createCustomBoard(int size, int[][] ladders, int[][] snakes)
    }

    class GameController {
        -GameService gameService
        -Scanner scanner
        -ConsoleGameDisplay display
        +GameController()
        +GameController(GameService gameService, Scanner scanner)
        +void startGame()
        -List~Player~ setupPlayers()
        -int getValidPlayerCount()
        -void playGameLoop()
        -void waitForEnter()
        -void askForReplay()
        +void displayGameStatus()
    }

    class SnakeLadderGame {
        +static void main(String[] args)
    }

    %% Inheritance Relationships
    SpecialCell <|-- Ladder
    SpecialCell <|-- Snake
    Dice <|.. StandardDice
    GameDisplay <|.. ConsoleGameDisplay

    %% Composition Relationships
    Board *-- SpecialCell
    GameService *-- Board
    GameService *-- Player
    GameService *-- Dice
    GameService *-- GameDisplay
    GameController *-- GameService

    %% Dependencies
    BoardFactory ..> Board
    BoardFactory ..> Ladder
    BoardFactory ..> Snake
    GameController ..> BoardFactory
    GameController ..> StandardDice
    SnakeLadderGame ..> GameController
```
