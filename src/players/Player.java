package tictactoe.players;

import tictactoe.enums.PieceType;
import tictactoe.enums.PlayerType;
import tictactoe.models.Board;

public interface Player {
    String getName();
    PieceType getPieceType();
    PlayerType getPlayerType();
    int[] makeMove(Board board);
}
