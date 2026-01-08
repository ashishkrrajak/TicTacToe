package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.enums.PieceType;
import tictactoe.models.Board;
import tictactoe.models.GameState;
import tictactoe.models.MoveRecord;
import tictactoe.observers.GameEventListener;
import tictactoe.players.Player;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeGame {
    private final Board board;
    private final Player[] players;
    private int currentPlayerIndex;
    private GameStatus status;
    private Player winner;
    private final List<MoveRecord> moveHistory;
    private final List<GameState> stateHistory;
    private final List<GameEventListener> listeners;

    public TicTacToeGame(int boardSize, Player player1, Player player2) {
        this.board = new Board(boardSize);
        this.players = new Player[]{player1, player2};
        this.currentPlayerIndex = 0;
        this.status = GameStatus.NOT_STARTED;
        this.moveHistory = new ArrayList<>();
        this.stateHistory = new ArrayList<>();
        this.listeners = new ArrayList<>();
    }

    public void addListener(GameEventListener listener) {
        listeners.add(listener);
    }

    public void removeListener(GameEventListener listener) {
        listeners.remove(listener);
    }

    public void startGame() {
        status = GameStatus.IN_PROGRESS;
        notifyGameStart();
        saveState();
    }

    public boolean makeMove(int row, int col) {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }

        Player currentPlayer = getCurrentPlayer();

        if (!board.isValidMove(row, col)) {
            notifyInvalidMove(currentPlayer, row, col);
            return false;
        }

        board.placePiece(row, col, currentPlayer.getPieceType());
        moveHistory.add(new MoveRecord(currentPlayer, row, col));
        notifyMove(currentPlayer, row, col);

        // Check for win
        if (board.checkWin(currentPlayer.getPieceType())) {
            winner = currentPlayer;
            status = (currentPlayer.getPieceType() == PieceType.X) ? GameStatus.X_WINS : GameStatus.O_WINS;
            notifyWin(currentPlayer);
            notifyGameEnd(status);
            return true;
        }

        // Check for draw
        if (board.isFull()) {
            status = GameStatus.DRAW;
            notifyDraw();
            notifyGameEnd(status);
            return true;
        }

        // Switch player
        currentPlayerIndex = (currentPlayerIndex + 1) % 2;
        saveState();
        return true;
    }

    public void playGame() {
        startGame();
        board.display();

        while (status == GameStatus.IN_PROGRESS) {
            Player currentPlayer = getCurrentPlayer();
            int[] move = currentPlayer.makeMove(board);

            if (move != null) {
                makeMove(move[0], move[1]);
                board.display();
            } else {
                // No valid moves (shouldn't happen in TicTacToe if game is in progress)
                break;
            }
        }
    }

    // Undo last move
    public boolean undoLastMove() {
        if (moveHistory.isEmpty()) {
            return false;
        }

        MoveRecord lastMove = moveHistory.remove(moveHistory.size() - 1);
        // Would need to restore board state - simplified for demo
        System.out.println("Undoing move: " + lastMove);
        return true;
    }

    private void saveState() {
        stateHistory.add(new GameState(board, currentPlayerIndex, status, moveHistory.size()));
    }

    // Notification methods
    private void notifyGameStart() {
        listeners.forEach(l -> l.onGameStart(players, board.getSize()));
    }

    private void notifyMove(Player player, int row, int col) {
        listeners.forEach(l -> l.onMove(player, row, col));
    }

    private void notifyInvalidMove(Player player, int row, int col) {
        listeners.forEach(l -> l.onInvalidMove(player, row, col));
    }

    private void notifyWin(Player winner) {
        listeners.forEach(l -> l.onWin(winner));
    }

    private void notifyDraw() {
        listeners.forEach(l -> l.onDraw());
    }

    private void notifyGameEnd(GameStatus status) {
        listeners.forEach(l -> l.onGameEnd(status));
    }

    // Getters
    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return players[currentPlayerIndex];
    }

    public GameStatus getStatus() {
        return status;
    }

    public Player getWinner() {
        return winner;
    }

    public List<MoveRecord> getMoveHistory() {
        return new ArrayList<>(moveHistory);
    }

    public Player[] getPlayers() {
        return players.clone();
    }

    public void displayMoveHistory() {
        System.out.println("\n=== Move History ===");
        for (int i = 0; i < moveHistory.size(); i++) {
            System.out.println("Move " + (i + 1) + ": " + moveHistory.get(i));
        }
    }
}
