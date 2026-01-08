package tictactoe.models;

import tictactoe.enums.PieceType;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int size;
    private final PieceType[][] grid;
    private int moveCount;

    public Board(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3");
        }
        this.size = size;
        this.grid = new PieceType[size][size];
        this.moveCount = 0;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = PieceType.EMPTY;
            }
        }
    }

    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size && grid[row][col] == PieceType.EMPTY;
    }

    public boolean isEmpty(int row, int col) {
        return grid[row][col] == PieceType.EMPTY;
    }

    public boolean placePiece(int row, int col, PieceType piece) {
        if (!isValidMove(row, col)) {
            return false;
        }
        grid[row][col] = piece;
        moveCount++;
        return true;
    }

    public PieceType getPiece(int row, int col) {
        return grid[row][col];
    }

    public boolean isFull() {
        return moveCount >= size * size;
    }

    public List<int[]> getAvailableMoves() {
        List<int[]> moves = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == PieceType.EMPTY) {
                    moves.add(new int[]{i, j});
                }
            }
        }
        return moves;
    }

    // Win checking - extensible for any board size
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

    private boolean checkColumns(PieceType piece) {
        for (int j = 0; j < size; j++) {
            boolean win = true;
            for (int i = 0; i < size; i++) {
                if (grid[i][j] != piece) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private boolean checkDiagonals(PieceType piece) {
        // Main diagonal
        boolean mainDiagonal = true;
        for (int i = 0; i < size; i++) {
            if (grid[i][i] != piece) {
                mainDiagonal = false;
                break;
            }
        }
        if (mainDiagonal) return true;

        // Anti-diagonal
        boolean antiDiagonal = true;
        for (int i = 0; i < size; i++) {
            if (grid[i][size - 1 - i] != piece) {
                antiDiagonal = false;
                break;
            }
        }
        return antiDiagonal;
    }

    public Board copy() {
        Board newBoard = new Board(size);
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                newBoard.grid[i][j] = this.grid[i][j];
            }
        }
        newBoard.moveCount = this.moveCount;
        return newBoard;
    }

    public int getSize() {
        return size;
    }

    public void display() {
        System.out.println();
        for (int i = 0; i < size; i++) {
            System.out.print(" ");
            for (int j = 0; j < size; j++) {
                System.out.print(" " + grid[i][j].getSymbol() + " ");
                if (j < size - 1) System.out.print("|");
            }
            System.out.println();
            if (i < size - 1) {
                System.out.print(" ");
                for (int j = 0; j < size; j++) {
                    System.out.print("---");
                    if (j < size - 1) System.out.print("+");
                }
                System.out.println();
            }
        }
        System.out.println();
    }
}
