package tictactoe.enums;

public enum PieceType {
    X('X'), O('O'), EMPTY(' ');

    private final char symbol;

    PieceType(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
