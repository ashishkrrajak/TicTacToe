package tictactoe.models;

import tictactoe.players.Player;

public class MoveRecord {
    private final Player player;
    private final int row;
    private final int col;
    private final long timestamp;

    public MoveRecord(Player player, int row, int col) {
        this.player = player;
        this.row = row;
        this.col = col;
        this.timestamp = System.currentTimeMillis();
    }

    public Player getPlayer() {
        return player;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return player.getName() + " -> (" + row + ", " + col + ")";
    }
}
