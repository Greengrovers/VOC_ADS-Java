package lecture.chapter08;
//Test für PlaceQueen und ChessBoard
public class PlaceQueen extends ChessBoard {

    public boolean placeQueen(boolean[][] board, int line) {
        int n = board.length;

        // Basisfall: alle Zeilen erfolgreich belegt
        if (line == n) {
            return true;
        }

        // Jede Spalte in dieser Zeile ausprobieren
        for (int column = 0; column < n; column++) {
            if (checkPosition(board, column, line)) {
                board[line][column] = true; // Dame setzen

                // Rekursiv nächste Zeile lösen
                if (placeQueen(board, line + 1)) {
                    return true;
                }

                // Backtracking: Dame wieder entfernen
                board[line][column] = false;
            }
        }

        // In keiner Spalte der Zeile konnte eine Dame gültig platziert werden
        return false;
    }
}

