package tictactoe.observers;

import tictactoe.enums.GameStatus;
import tictactoe.players.Player;

public interface GameEventListener {
    void onGameStart(Player[] players, int boardSize);
    void onMove(Player player, int row, int col);
    void onInvalidMove(Player player, int row, int col);
    void onWin(Player winner);
    void onDraw();
    void onGameEnd(GameStatus status);
}
