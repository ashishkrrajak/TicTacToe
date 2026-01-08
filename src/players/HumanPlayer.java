package tictactoe.players;

import tictactoe.enums.PieceType;
import tictactoe.enums.PlayerType;
import tictactoe.models.Board;

import java.util.List;
import java.util.Random;

public class HumanPlayer implements Player {
    private final String name;
    private final PieceType pieceType;

    public HumanPlayer(String name, PieceType pieceType) {
        this.name = name;
        this.pieceType = pieceType;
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
        return PlayerType.HUMAN;
    }

    @Override
    public int[] makeMove(Board board) {
        // In a real implementation, this would get input from user
        // For demo, we'll use random valid move
        return getRandomValidMove(board);
    }

    private int[] getRandomValidMove(Board board) {
        List<int[]> validMoves = board.getAvailableMoves();
        if (validMoves.isEmpty()) return null;
        Random random = new Random();
        return validMoves.get(random.nextInt(validMoves.size()));
    }
}
