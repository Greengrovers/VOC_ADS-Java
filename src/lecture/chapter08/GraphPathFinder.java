package lecture.chapter08;

public class GraphPathFinder {


    public boolean existPath(int[][] adjazenzMatrix, int start, int end) {
        boolean[] visited = new boolean[adjazenzMatrix.length];
        return dfs(adjazenzMatrix, start, end, visited);
    }

    private boolean dfs(int[][] matrix, int current, int end, boolean[] visited) {
        // Ziel erreicht
        if (current == end) {
            return true;
        }

        visited[current] = true;

        // Alle Nachbarn prüfen
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[current][i] != 0 && !visited[i]) {
                if (dfs(matrix, i, end, visited)) {
                    return true;
                }
            }
        }

        // Kein Pfad von diesem Knoten aus gefunden
        return false;
    }
}

