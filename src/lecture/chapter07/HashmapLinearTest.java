package lecture.chapter07;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;

public class HashmapLinearTest {

    @Test
    public void putGetUpdateRemove() {
        HashmapLinear m = new HashmapLinear(2); // 4 slots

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
        assertFalse(m.remove("a"));
    }

    @Test
    public void tombstoneDoesNotBreakSearchChain() {
        HashmapLinear m = new HashmapLinear(2); // klein -> schnell voll

        // viele Inserts -> garantiert Sondier-Ketten
        for (int i = 0; i < 50; i++) {
            m.put("k" + i, i);
        }

        // lösche ein Element "in der Mitte"
        assertTrue(m.remove("k10"));
        assertNull(m.get("k10"));

        // andere müssen weiterhin gefunden werden
        assertEquals(9, m.get("k9"));
        assertEquals(11, m.get("k11"));
        assertEquals(49, m.get("k49"));

        // neuer Insert soll auch funktionieren
        m.put("new", 1234);
        assertEquals(1234, m.get("new"));
    }

    @Test
    public void resizeKeepsAllEntries() {
        HashmapLinear m = new HashmapLinear(2);

        int n = 300;
        for (int i = 0; i < n; i++) {
            m.put("x" + i, i);
        }
        for (int i = 0; i < n; i++) {
            assertEquals(i, m.get("x" + i));
        }
    }
}
