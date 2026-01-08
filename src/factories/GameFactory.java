package tictactoe.factories;

import tictactoe.TicTacToeGame;
import tictactoe.enums.PieceType;
import tictactoe.players.ComputerPlayer;
import tictactoe.players.HumanPlayer;
import tictactoe.players.Player;
import tictactoe.strategies.MoveStrategy;

public class GameFactory {
    public static TicTacToeGame createStandardGame(String player1Name, String player2Name) {
        Player player1 = new HumanPlayer(player1Name, PieceType.X);
        Player player2 = new HumanPlayer(player2Name, PieceType.O);
        return new TicTacToeGame(3, player1, player2);
    }

    public static TicTacToeGame createGameVsComputer(String playerName, MoveStrategy strategy) {
        Player human = new HumanPlayer(playerName, PieceType.X);
        Player computer = new ComputerPlayer("Computer", PieceType.O, strategy);
        return new TicTacToeGame(3, human, computer);
    }

    public static TicTacToeGame createLargeGame(String player1Name, String player2Name, int size) {
        Player player1 = new HumanPlayer(player1Name, PieceType.X);
        Player player2 = new HumanPlayer(player2Name, PieceType.O);
        return new TicTacToeGame(size, player1, player2);
    }

    public static TicTacToeGame createComputerVsComputer(MoveStrategy strategy1, MoveStrategy strategy2) {
        Player computer1 = new ComputerPlayer("Computer-X", PieceType.X, strategy1);
        Player computer2 = new ComputerPlayer("Computer-O", PieceType.O, strategy2);
        return new TicTacToeGame(3, computer1, computer2);
    }
}
