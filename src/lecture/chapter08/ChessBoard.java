package lecture.chapter08;

public class ChessBoard {


    public boolean checkPosition(boolean[][] board, int column, int line) {
        int n = board.length;

        // gleiche Spalte prüfen
        for (int i = 0; i < line; i++) {
            if (board[i][column]) {
                return false;
            }
        }

        // linke obere Diagonale prüfen
        for (int i = line - 1, j = column - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j]) {
                return false;
            }
        }

        // rechte obere Diagonale prüfen
        for (int i = line - 1, j = column + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j]) {
                return false;
            }
        }

        return true;
    }
}

