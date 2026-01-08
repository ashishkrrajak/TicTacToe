package tictactoe.strategies;

import tictactoe.enums.PieceType;
import tictactoe.models.Board;

public class MinimaxStrategy implements MoveStrategy {
    @Override
    public int[] getNextMove(Board board, PieceType pieceType) {
        int[] bestMove = null;
        int bestScore = Integer.MIN_VALUE;

        for (int[] move : board.getAvailableMoves()) {
            Board tempBoard = board.copy();
            tempBoard.placePiece(move[0], move[1], pieceType);
            int score = minimax(tempBoard, 0, false, pieceType);
            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    private int minimax(Board board, int depth, boolean isMaximizing, PieceType originalPiece) {
        PieceType opponent = (originalPiece == PieceType.X) ? PieceType.O : PieceType.X;

        // Check terminal states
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
}
