package lecture.chapter07;

import org.junit.Test;

import static org.junit.Assert.*;


public class HashmapTest {

    @Test
    public void putGetUpdateRemove() {
        Hashmap m = new Hashmap(2); // 4 buckets (klein -> schneller resize/kollisionen)

        assertNull(m.get("a"));

        m.put("a", 1);
        m.put("b", 2);

        assertEquals(1, m.get("a"));
        assertEquals(2, m.get("b"));

        // update
        m.put("a", 99);
        assertEquals(99, m.get("a"));

        // remove
        assertTrue(m.remove("a"));
        assertNull(m.get("a"));

        // remove non-existing
        assertFalse(m.remove("a"));
    }

    @Test
    public void manyInsertsResizeKeepsAllEntries() {
        Hashmap m = new Hashmap(2); // startet klein

        int n = 200;
        for (int i = 0; i < n; i++) {
            m.put("k" + i, i);
        }

        for (int i = 0; i < n; i++) {
            assertEquals(i, m.get("k" + i));
        }

        // ein paar löschen
        for (int i = 0; i < n; i += 3) {
            assertTrue(m.remove("k" + i));
        }

        for (int i = 0; i < n; i++) {
            Object v = m.get("k" + i);
            if (i % 3 == 0) assertNull(v);
            else assertEquals(i, v);
        }
    }
}

