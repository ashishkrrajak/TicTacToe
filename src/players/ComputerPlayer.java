package tictactoe.players;

import tictactoe.enums.PieceType;
import tictactoe.enums.PlayerType;
import tictactoe.models.Board;
import tictactoe.strategies.MoveStrategy;

public class ComputerPlayer implements Player {
    private final String name;
    private final PieceType pieceType;
    private final MoveStrategy strategy;

    public ComputerPlayer(String name, PieceType pieceType, MoveStrategy strategy) {
        this.name = name;
        this.pieceType = pieceType;
        this.strategy = strategy;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public PieceType getPieceType() {
        return pieceType;
    }

    @Override
    public PlayerType getPlayerType() {
        return PlayerType.COMPUTER;
    }

    @Override
    public int[] makeMove(Board board) {
        return strategy.getNextMove(board, pieceType);
    }
}
