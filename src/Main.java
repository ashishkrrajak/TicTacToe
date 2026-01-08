package tictactoe;

import tictactoe.factories.GameFactory;
import tictactoe.observers.ConsoleGameLogger;
import tictactoe.strategies.MinimaxStrategy;
import tictactoe.strategies.RandomMoveStrategy;
import tictactoe.strategies.SmartMoveStrategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Demo 1: Standard Human vs Human Game ===\n");
        TicTacToeGame game1 = GameFactory.createStandardGame("Alice", "Bob");
        game1.addListener(new ConsoleGameLogger());
        game1.playGame();
        game1.displayMoveHistory();

        System.out.println("\n\n=== Demo 2: Human vs Smart Computer ===\n");
        TicTacToeGame game2 = GameFactory.createGameVsComputer("Player", new SmartMoveStrategy());
        game2.addListener(new ConsoleGameLogger());
        game2.playGame();
        game2.displayMoveHistory();

        System.out.println("\n\n=== Demo 3: Computer vs Computer (Random vs Smart) ===\n");
        TicTacToeGame game3 = GameFactory.createComputerVsComputer(
            new RandomMoveStrategy(),
            new SmartMoveStrategy()
        );
        game3.addListener(new ConsoleGameLogger());
        game3.playGame();
        game3.displayMoveHistory();

        System.out.println("\n\n=== Demo 4: Large Board (5x5) ===\n");
        TicTacToeGame game4 = GameFactory.createLargeGame("Player1", "Player2", 5);
        game4.addListener(new ConsoleGameLogger());
        game4.playGame();

        System.out.println("\n\n=== Demo 5: Computer vs Computer (Minimax vs Smart) ===\n");
        TicTacToeGame game5 = GameFactory.createComputerVsComputer(
            new MinimaxStrategy(),
            new SmartMoveStrategy()
        );
        game5.addListener(new ConsoleGameLogger());
        game5.playGame();
        game5.displayMoveHistory();
    }
}
