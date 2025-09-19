package Tic_Tac_Toe;

import java.util.Scanner;

public class TicTacToegame {
    private Game board;
    private Player player1;
    private Player player2;

    public TicTacToegame(Player p1, Player p2) {
        this.player1 = p1;
        this.player2 = p2;
        this.board = new Game();
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        Player current = player1;
        boolean gameOn = true;

        while (gameOn) {
            board.printBoard();
            System.out.println(current.getName() + "'s turn (" + current.getSymbol() + ")");
            System.out.print("Enter row and column (0, 1, 2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (!board.placeMove(row, col, current.getSymbol())) {
                System.out.println("Invalid move, try again!");
                continue;
            }

            if (board.checkWin(current.getSymbol())) {
                board.printBoard();
                System.out.println(current.getName() + " wins! 🎉");
                gameOn = false;
            } else if (board.isFull()) {
                board.printBoard();
                System.out.println("It's a draw!");
                gameOn = false;
            } else {
                current = (current == player1) ? player2 : player1;
            }
        }
        scanner.close();
    }
}
