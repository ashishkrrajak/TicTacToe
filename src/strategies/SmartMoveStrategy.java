package tictactoe.strategies;

import tictactoe.enums.PieceType;
import tictactoe.models.Board;

import java.util.List;

public class SmartMoveStrategy implements MoveStrategy {
    @Override
    public int[] getNextMove(Board board, PieceType pieceType) {
        int size = board.getSize();
        PieceType opponent = (pieceType == PieceType.X) ? PieceType.O : PieceType.X;

        // Priority 1: Check if we can win
        int[] winningMove = findWinningMove(board, pieceType);
        if (winningMove != null) return winningMove;

        // Priority 2: Block opponent's winning move
        int[] blockingMove = findWinningMove(board, opponent);
        if (blockingMove != null) return blockingMove;

        // Priority 3: Take center if available
        int center = size / 2;
        if (board.isEmpty(center, center)) {
            return new int[]{center, center};
        }

        // Priority 4: Take a corner
        int[][] corners = {{0, 0}, {0, size-1}, {size-1, 0}, {size-1, size-1}};
        for (int[] corner : corners) {
            if (board.isEmpty(corner[0], corner[1])) {
                return corner;
            }
        }

        // Priority 5: Take any available move
        List<int[]> available = board.getAvailableMoves();
        if (!available.isEmpty()) {
            return available.get(0);
        }

        return null;
    }

    private int[] findWinningMove(Board board, PieceType pieceType) {
        List<int[]> available = board.getAvailableMoves();
        for (int[] move : available) {
            // Try the move
            Board tempBoard = board.copy();
            tempBoard.placePiece(move[0], move[1], pieceType);
            if (tempBoard.checkWin(pieceType)) {
                return move;
            }
        }
        return null;
    }
}
