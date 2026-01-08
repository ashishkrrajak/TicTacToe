package tictactoe.strategies;

import tictactoe.enums.PieceType;
import tictactoe.models.Board;

public interface MoveStrategy {
    int[] getNextMove(Board board, PieceType pieceType);
}
