package Tic_Tac_Toe;

public class Main {
     public static void main(String[] args) {
        Player p1 = new Player("Harsha", 'X');
        Player p2 = new Player("Hoysala", 'O');

        TicTacToegame game = new TicTacToegame(p1, p2);
        game.start();
    }
}
