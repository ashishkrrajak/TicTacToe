# Tic-Tac-Toe Game - Low Level Design

## Table of Contents
1. [Problem Statement](#problem-statement)
2. [Requirements](#requirements)
3. [Design Patterns Used](#design-patterns-used)
4. [Class Design](#class-design)
5. [UML Diagram Explanation](#uml-diagram-explanation)
6. [Code Walkthrough](#code-walkthrough)
7. [Key Design Decisions](#key-design-decisions)
8. [Extensibility](#extensibility)

---

## Problem Statement

Design a Tic-Tac-Toe game system that can:
- Support a configurable board size (default 3x3, extensible to NxN)
- Handle two players (Human vs Human, Human vs Computer, Computer vs Computer)
- Validate moves and detect invalid moves
- Detect win conditions (row, column, diagonal)
- Detect draw conditions
- Support different AI strategies for computer players
- Track game history for replay/undo functionality

---

## Requirements

### Functional Requirements
1. The game should support a configurable board size (minimum 3x3)
2. Two players take turns placing their pieces (X and O)
3. A player wins by completing a row, column, or diagonal
4. The game ends in a draw if the board is full with no winner
5. Invalid moves should be rejected with appropriate feedback
6. Support for Human players and Computer players
7. Computer players should have configurable difficulty levels

### Non-Functional Requirements
1. The system should be extensible for larger board sizes
2. AI strategies should be pluggable and interchangeable
3. Game events should be observable for UI integration
4. Game state should be trackable for undo/replay functionality

---

## Design Patterns Used

### 1. Strategy Pattern
**Used in:** `Player` interface and `MoveStrategy` interface

**Why:** Different players (Human, Computer) and different AI algorithms need different behavior. The Strategy pattern allows:
- Interchangeable player implementations
- Multiple AI difficulty levels
- Easy addition of new strategies

```java
interface Player {
    int[] makeMove(Board board);
}

interface MoveStrategy {
    int[] getNextMove(Board board, PieceType pieceType);
}
```

#### AI Strategies Implemented:
1. **RandomMoveStrategy:** Picks any available move randomly
2. **SmartMoveStrategy:** Uses heuristics (win, block, center, corners)
3. **MinimaxStrategy:** Optimal play using minimax algorithm

### 2. Factory Pattern
**Used in:** `GameFactory` class

**Why:** Creating games with different configurations (Human vs Human, Human vs Computer, different board sizes) is complex. The Factory pattern:
- Encapsulates object creation logic
- Provides intuitive creation methods
- Hides complexity from the client

```java
class GameFactory {
    public static TicTacToeGame createStandardGame(String p1, String p2);
    public static TicTacToeGame createGameVsComputer(String name, MoveStrategy strategy);
    public static TicTacToeGame createLargeGame(String p1, String p2, int size);
    public static TicTacToeGame createComputerVsComputer(MoveStrategy s1, MoveStrategy s2);
}
```

### 3. Observer Pattern
**Used in:** `GameEventListener` interface

**Why:** Multiple components may need to react to game events (UI updates, logging, analytics). The Observer pattern:
- Decouples game logic from presentation
- Allows multiple simultaneous observers
- Enables easy addition of new event handlers

```java
interface GameEventListener {
    void onGameStart(Player[] players, int boardSize);
    void onMove(Player player, int row, int col);
    void onInvalidMove(Player player, int row, int col);
    void onWin(Player winner);
    void onDraw();
    void onGameEnd(GameStatus status);
}
```

### 4. Memento Pattern
**Used in:** `GameState` and `MoveRecord` classes

**Why:** Game state needs to be captured for undo functionality and replay. The Memento pattern:
- Captures internal state without violating encapsulation
- Enables undo/redo operations
- Allows game replay and analysis

```java
class GameState {
    private final PieceType[][] boardState;
    private final int currentPlayerIndex;
    private final GameStatus status;
    private final int moveNumber;
}
```

---

## Class Design

### Core Classes

| Class | Responsibility |
|-------|---------------|
| `TicTacToeGame` | Main game controller, manages game flow |
| `Board` | Represents the game board, handles move validation and win detection |
| `Player` | Interface for all player types |
| `HumanPlayer` | Human player implementation |
| `ComputerPlayer` | Computer player with configurable strategy |

### Strategy Classes

| Class | Responsibility |
|-------|---------------|
| `MoveStrategy` | Interface for move calculation algorithms |
| `RandomMoveStrategy` | Random move selection |
| `SmartMoveStrategy` | Heuristic-based move selection |
| `MinimaxStrategy` | Optimal move using minimax algorithm |

### Supporting Classes

| Class | Responsibility |
|-------|---------------|
| `GameFactory` | Creates game instances with various configurations |
| `GameState` | Captures game state for history |
| `MoveRecord` | Records individual moves |
| `GameEventListener` | Interface for game event observers |
| `ConsoleGameLogger` | Console-based event logger |

---

## UML Diagram Explanation

The class diagram shows the following relationships:

### Inheritance (Is-A)
- `HumanPlayer`, `ComputerPlayer` implement `Player`
- `RandomMoveStrategy`, `SmartMoveStrategy`, `MinimaxStrategy` implement `MoveStrategy`
- `ConsoleGameLogger` implements `GameEventListener`

### Composition (Has-A, Strong)
- `TicTacToeGame` has `Board` (board is part of game)
- `TicTacToeGame` has `Player[]` (players belong to game)
- `Board` contains `PieceType[][]` grid

### Aggregation (Has-A, Weak)
- `TicTacToeGame` has `GameState` history
- `TicTacToeGame` has `MoveRecord` history
- `TicTacToeGame` has `GameEventListener` observers

### Association
- `ComputerPlayer` uses `MoveStrategy`
- `GameFactory` creates `TicTacToeGame`

---

## Code Walkthrough

### 1. Creating a Game

```java
// Standard game between two humans
TicTacToeGame game = GameFactory.createStandardGame("Alice", "Bob");

// Human vs Computer with smart AI
TicTacToeGame game = GameFactory.createGameVsComputer("Player", new SmartMoveStrategy());

// Large board game
TicTacToeGame game = GameFactory.createLargeGame("Player1", "Player2", 5);
```

### 2. Making a Move

```java
public boolean makeMove(int row, int col) {
    if (status != GameStatus.IN_PROGRESS) return false;

    Player currentPlayer = getCurrentPlayer();

    // Validate move
    if (!board.isValidMove(row, col)) {
        notifyInvalidMove(currentPlayer, row, col);
        return false;
    }

    // Place piece
    board.placePiece(row, col, currentPlayer.getPieceType());
    moveHistory.add(new MoveRecord(currentPlayer, row, col));
    notifyMove(currentPlayer, row, col);

    // Check for win
    if (board.checkWin(currentPlayer.getPieceType())) {
        winner = currentPlayer;
        status = GameStatus.X_WINS / GameStatus.O_WINS;
        notifyWin(currentPlayer);
        return true;
    }

    // Check for draw
    if (board.isFull()) {
        status = GameStatus.DRAW;
        notifyDraw();
        return true;
    }

    // Switch player
    currentPlayerIndex = (currentPlayerIndex + 1) % 2;
    return true;
}
```

### 3. Win Detection

```java
public boolean checkWin(PieceType piece) {
    return checkRows(piece) || checkColumns(piece) || checkDiagonals(piece);
}

private boolean checkRows(PieceType piece) {
    for (int i = 0; i < size; i++) {
        boolean win = true;
        for (int j = 0; j < size; j++) {
            if (grid[i][j] != piece) {
                win = false;
                break;
            }
        }
        if (win) return true;
    }
    return false;
}

// Similar for columns and diagonals...
```

### 4. Smart AI Strategy

```java
public int[] getNextMove(Board board, PieceType pieceType) {
    // Priority 1: Win if possible
    int[] winningMove = findWinningMove(board, pieceType);
    if (winningMove != null) return winningMove;

    // Priority 2: Block opponent's winning move
    int[] blockingMove = findWinningMove(board, opponent);
    if (blockingMove != null) return blockingMove;

    // Priority 3: Take center
    if (board.isEmpty(center, center)) return new int[]{center, center};

    // Priority 4: Take corners
    for (int[] corner : corners) {
        if (board.isEmpty(corner[0], corner[1])) return corner;
    }

    // Priority 5: Any available move
    return board.getAvailableMoves().get(0);
}
```

### 5. Minimax Algorithm

```java
private int minimax(Board board, int depth, boolean isMaximizing, PieceType originalPiece) {
    // Terminal states
    if (board.checkWin(originalPiece)) return 10 - depth;
    if (board.checkWin(opponent)) return depth - 10;
    if (board.isFull()) return 0;

    if (isMaximizing) {
        int bestScore = Integer.MIN_VALUE;
        for (int[] move : board.getAvailableMoves()) {
            Board tempBoard = board.copy();
            tempBoard.placePiece(move[0], move[1], originalPiece);
            int score = minimax(tempBoard, depth + 1, false, originalPiece);
            bestScore = Math.max(bestScore, score);
        }
        return bestScore;
    } else {
        int bestScore = Integer.MAX_VALUE;
        for (int[] move : board.getAvailableMoves()) {
            Board tempBoard = board.copy();
            tempBoard.placePiece(move[0], move[1], opponent);
            int score = minimax(tempBoard, depth + 1, true, originalPiece);
            bestScore = Math.min(bestScore, score);
        }
        return bestScore;
    }
}
```

---

## Key Design Decisions

### 1. Extensible Board Size
- Board works with any NxN size (3x3, 5x5, etc.)
- Win detection algorithms scale with board size
- Same codebase supports standard and large games

### 2. Polymorphic Players
- `Player` interface abstracts player behavior
- `HumanPlayer` and `ComputerPlayer` share the same interface
- Easy to add new player types (NetworkPlayer, etc.)

### 3. Pluggable AI Strategies
- `MoveStrategy` interface allows different algorithms
- Strategies can be swapped at runtime
- Easy to add new difficulty levels

### 4. Immutable Game History
- `MoveRecord` objects are immutable
- `GameState` captures complete snapshots
- Enables replay and analysis

### 5. Event-Driven Architecture
- All game events trigger notifications
- UI can update reactively
- Easy to add logging, analytics, network sync

---

## Extensibility

### Adding New AI Strategies
1. Create new class implementing `MoveStrategy`
2. Implement `getNextMove()` method
3. Use with `ComputerPlayer`

Example: Monte Carlo Tree Search
```java
class MCTSStrategy implements MoveStrategy {
    @Override
    public int[] getNextMove(Board board, PieceType pieceType) {
        // Implement MCTS algorithm
    }
}
```

### Adding New Player Types
1. Create new class implementing `Player`
2. Implement all interface methods
3. Add factory method if needed

Example: Network Player
```java
class NetworkPlayer implements Player {
    private final NetworkConnection connection;

    @Override
    public int[] makeMove(Board board) {
        return connection.receiveMove();
    }
}
```

### Adding Game Variants
1. Extend `Board` or `TicTacToeGame`
2. Override win detection if needed
3. Add variant-specific rules

Examples:
- **Ultimate Tic-Tac-Toe:** 9 small boards in a 3x3 grid
- **3D Tic-Tac-Toe:** 4x4x4 cube
- **Connect Four:** Gravity-based piece placement

### Adding Features
- **Timer:** Add time limit per move
- **Score Tracking:** Track wins across games
- **Replay:** Play back recorded games
- **Hints:** Suggest best moves to human players

---

## Time and Space Complexity

### Move Operations
| Operation | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| Place Piece | O(1) | O(1) |
| Check Valid Move | O(1) | O(1) |
| Check Win (Row) | O(N) | O(1) |
| Check Win (Column) | O(N) | O(1) |
| Check Win (Diagonal) | O(N) | O(1) |
| Check Win (All) | O(N) | O(1) |

### AI Strategies
| Strategy | Time Complexity | Space Complexity |
|----------|----------------|------------------|
| Random | O(N^2) | O(N^2) |
| Smart | O(N^2 * N^2) | O(N^2) |
| Minimax | O(N^2!) | O(N^2 * depth) |

Note: Minimax can be optimized with alpha-beta pruning to O((N^2)!/2)

---

## Interview Tips

1. **Start with Requirements:**
   - Board size (standard 3x3 or configurable)
   - Player types (Human, Computer, Network)
   - Win conditions and draw detection

2. **Identify Core Entities:**
   - Board, Player, Game, Move
   - Separate AI logic from game logic

3. **Apply Design Patterns:**
   - Strategy for AI algorithms
   - Factory for game creation
   - Observer for event handling
   - Memento for state management

4. **Consider Edge Cases:**
   - Invalid moves (out of bounds, occupied cell)
   - Game already ended
   - Draw detection
   - Large board performance

5. **Discuss Trade-offs:**
   - Simple AI vs. optimal play
   - Memory for history vs. no undo
   - Extensibility vs. simplicity

---

## Sample Game Output

```
========================================
          TIC-TAC-TOE GAME
========================================
Board Size: 3x3
Player 1: Alice (X)
Player 2: Bob (O)
========================================

   X |   |
 ----+----+----
     | O |
 ----+----+----
     |   |

Alice (X) placed at (0, 0)
Bob (O) placed at (1, 1)

   X | X |
 ----+----+----
     | O |
 ----+----+----
   O |   |

...

****************************************
  WINNER: Alice (X)!
****************************************

=== Move History ===
Move 1: Alice -> (0, 0)
Move 2: Bob -> (1, 1)
Move 3: Alice -> (0, 1)
Move 4: Bob -> (2, 0)
Move 5: Alice -> (0, 2)
```

---

## References
- Design Patterns: Elements of Reusable Object-Oriented Software (Gang of Four)
- Head First Design Patterns
- Artificial Intelligence: A Modern Approach (for Minimax algorithm)

