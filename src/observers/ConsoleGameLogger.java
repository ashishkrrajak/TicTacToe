package tictactoe.observers;

import tictactoe.enums.GameStatus;
import tictactoe.players.Player;

public class ConsoleGameLogger implements GameEventListener {
    @Override
    public void onGameStart(Player[] players, int boardSize) {
        System.out.println("========================================");
        System.out.println("          TIC-TAC-TOE GAME");
        System.out.println("========================================");
        System.out.println("Board Size: " + boardSize + "x" + boardSize);
        System.out.println("Player 1: " + players[0].getName() + " (" + players[0].getPieceType() + ")");
        System.out.println("Player 2: " + players[1].getName() + " (" + players[1].getPieceType() + ")");
        System.out.println("========================================\n");
    }

    @Override
    public void onMove(Player player, int row, int col) {
        System.out.println(player.getName() + " (" + player.getPieceType() + ") placed at (" + row + ", " + col + ")");
    }

    @Override
    public void onInvalidMove(Player player, int row, int col) {
        System.out.println("Invalid move by " + player.getName() + " at (" + row + ", " + col + ")");
    }

    @Override
    public void onWin(Player winner) {
        System.out.println("\n****************************************");
        System.out.println("  WINNER: " + winner.getName() + " (" + winner.getPieceType() + ")!");
        System.out.println("****************************************\n");
    }

    @Override
    public void onDraw() {
        System.out.println("\n========================================");
        System.out.println("           GAME ENDED IN DRAW");
        System.out.println("========================================\n");
    }

    @Override
    public void onGameEnd(GameStatus status) {
        System.out.println("Game Status: " + status);
    }
}
