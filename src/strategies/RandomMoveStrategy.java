package tictactoe.strategies;

import tictactoe.enums.PieceType;
import tictactoe.models.Board;

import java.util.List;
import java.util.Random;

public class RandomMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public int[] getNextMove(Board board, PieceType pieceType) {
        List<int[]> availableMoves = board.getAvailableMoves();
        if (availableMoves.isEmpty()) return null;
        return availableMoves.get(random.nextInt(availableMoves.size()));
    }
}
