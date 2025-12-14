package lecture.chapter05.tests;

import lecture.chapter05.heap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeapTest {

    @Test
    void testInsertMaintainsMinHeap() {
        heap h = new heap();

        h.insert(5);
        h.insert(3);
        h.insert(8);
        h.insert(1);
        h.insert(2);

        // Root muss Minimum sein
        assertEquals(1, h.root.data);

        // Heap-Eigenschaft prüfen
        assertTrue((Integer) h.root.data <= (Integer) h.root.left.data);
        assertTrue((Integer) h.root.data <= (Integer) h.root.right.data);
    }

    @Test
    void testSingleInsert() {
        heap h = new heap();
        h.insert(42);

        assertEquals(42, h.root.data);
    }

    @Test
            void testRemove(){
        heap h = new heap();

        int[] vals = {5, 3, 8, 1, 2, 7, 4, 6};
        for (int v : vals) h.insert(v);

        System.out.println("Root vor remove: " + h.root.data); // sollte 1 sein

        h.remove(1);
        System.out.println("Root nach remove(1): " + h.root.data); // sollte 2 sein

        h.remove(7);
        System.out.println("remove(7) done, root: " + h.root.data);
    }}







