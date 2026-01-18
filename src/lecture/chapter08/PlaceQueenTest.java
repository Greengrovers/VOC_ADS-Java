package lecture.chapter08;

import static org.junit.jupiter.api.Assertions.*;

public class PlaceQueenTest {

    public static void main(String[] args) {
        PlaceQueen pq = new PlaceQueen();

        // ===== Test: checkPosition (Aufgabe 1) =====
        boolean[][] board = new boolean[4][4];

        // Eine Dame setzen: (Zeile 0, Spalte 1)
        board[0][1] = true;

        System.out.println("checkPosition Tests (4x4, Queen at [0][1]):");
        System.out.println("Erwartet false (gleiche Spalte): " + pq.checkPosition(board, 1, 2));
        System.out.println("Erwartet false (Diagonale):     " + pq.checkPosition(board, 2, 1));
        System.out.println("Erwartet true (frei):          " + pq.checkPosition(board, 3, 2));

        // ===== Test: placeQueen (Aufgabe 2) =====
        boolean[][] board2 = new boolean[8][8];
        boolean solved = pq.placeQueen(board2, 0);

        System.out.println("\nplaceQueen Test (8 Damen):");
        System.out.println("Erwartet true: " + solved);

        if (solved) {
            System.out.println("Lösung (Q = Dame, . = leer):");
            printBoard(board2);
        }
    }

    private static void printBoard(boolean[][] board) {
        for (int line = 0; line < board.length; line++) {
            for (int col = 0; col < board.length; col++) {
                System.out.print(board[line][col] ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}
