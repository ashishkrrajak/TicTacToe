package tictactoe.models;

import tictactoe.enums.GameStatus;
import tictactoe.enums.PieceType;

public class GameState {
    private final PieceType[][] boardState;
    private final int currentPlayerIndex;
    private final GameStatus status;
    private final int moveNumber;

    public GameState(Board board, int currentPlayerIndex, GameStatus status, int moveNumber) {
        this.boardState = new PieceType[board.getSize()][board.getSize()];
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                this.boardState[i][j] = board.getPiece(i, j);
            }
        }
        this.currentPlayerIndex = currentPlayerIndex;
        this.status = status;
        this.moveNumber = moveNumber;
    }

    public PieceType[][] getBoardState() {
        return boardState;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public GameStatus getStatus() {
        return status;
    }

    public int getMoveNumber() {
        return moveNumber;
    }
}
