package lecture.chapter08;

import static org.junit.jupiter.api.Assertions.*;

public class GraphPathFinderTest {

    public static void main(String[] args) {
        GraphPathFinder finder = new GraphPathFinder();

        // Beispielgraph mit 5 Knoten (0..4)
        // Kanten: 0-1, 1-2, 2-3  (4 ist isoliert)
        int[][] m = {
                {0, 1, 0, 0, 0},
                {1, 0, 1, 0, 0},
                {0, 1, 0, 1, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0}
        };

        System.out.println("existPath Tests:");

        System.out.println("Erwartet true (0 -> 3):  " + finder.existPath(m, 0, 3));
        System.out.println("Erwartet true (3 -> 0):  " + finder.existPath(m, 3, 0));
        System.out.println("Erwartet false (0 -> 4): " + finder.existPath(m, 0, 4));
        System.out.println("Erwartet true (2 -> 2):  " + finder.existPath(m, 2, 2));
    }
}
