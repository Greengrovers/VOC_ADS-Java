package lecture.chapter06.tests;

import lecture.chapter06.prorityQueue;

public class priorityQueueTest {
    public static void main(String[] args) {
        prorityQueue pq = new prorityQueue();

        System.out.println("=== PriorityQueue Test ===");
        System.out.println("Regel: kleinere Zahl = höhere Priorität (extractMin liefert kleinste Zahl)");
        System.out.println("FIFO bei gleicher Priorität\n");

        // Einfügen: gemischt + gleiche Priorität für FIFO-Test
        pq.insert("A (p=5)", 5);
        pq.insert("B (p=2)", 2);
        pq.insert("C (p=2)", 2);  // gleiche Priorität wie B -> muss nach B kommen
        pq.insert("D (p=1)", 1);
        pq.insert("E (p=3)", 3);
        pq.insert("F (p=5)", 5);  // gleiche Priorität wie A -> muss nach A kommen

        // Erwartete Reihenfolge (nach extractMin):
        // D (1), B (2), C (2), E (3), A (5), F (5)

        String[] expected = {
                "D (p=1)",
                "B (p=2)",
                "C (p=2)",
                "E (p=3)",
                "A (p=5)",
                "F (p=5)"
        };

        boolean ok = true;

        for (int i = 0; i < expected.length; i++) {
            Object got = pq.extractMin();
            System.out.println("extractMin -> " + got + " | expected: " + expected[i]);
            if (got == null || !got.equals(expected[i])) ok = false;
        }

        // Danach muss sie leer sein
        System.out.println("\nempty() -> " + pq.empty() + " | expected: true");
        if (!pq.empty()) ok = false;

        // extractMin auf leerer Queue
        Object shouldBeNull = pq.extractMin();
        System.out.println("extractMin (leer) -> " + shouldBeNull + " | expected: null");
        if (shouldBeNull != null) ok = false;

        System.out.println("\n=== RESULT: " + (ok ? "OK ✅" : "FEHLER ❌") + " ===");
    }
}
