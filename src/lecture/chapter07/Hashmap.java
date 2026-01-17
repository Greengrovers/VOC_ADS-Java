package lecture.chapter07;

import lecture.chapter03.AVLTree;
import lecture.chapter03.IComparator;
import lecture.chapter03.IKey;
import lecture.chapter03.IFIterator;

public class Hashmap {

    protected static class Tuple {
        long hash; String key; Object val;
        Tuple(long h, String k, Object v) { hash = h; key = k; val = v; }
    }

    protected static class TupleKey implements IKey {
        String key;
        TupleKey(String k) { key = k; }
        @Override public boolean matches(Object data) { return key.equals(((Tuple)data).key); }
    }

    protected static class TupleComparator implements IComparator {
        @Override public int compare(Object a, Object b) {
            return ((Tuple)a).key.compareTo(((Tuple)b).key);
        }
        @Override
        public int compare(Object data, IKey key) {
            Tuple t = (Tuple) data;

            // Normalfall: Suche mit TupleKey (get/put)
            if (key instanceof TupleKey) {
                return t.key.compareTo(((TupleKey) key).key);
            }

            try {
                java.lang.reflect.Field f = key.getClass().getDeclaredField("data");
                f.setAccessible(true);
                Object ref = f.get(key);               // das ist das Tuple-Objekt (oder null)

                if (ref instanceof Tuple) {
                    return t.key.compareTo(((Tuple) ref).key);
                }
            } catch (Exception ignored) { }

            // Fallback: wenn es genau dieses Objekt ist, dann gleich
            if (key.matches(data)) return 0;

            // ansonsten irgendeine Richtung (damit der Baum weiterlaufen kann)
            return 1;
        }
    }

    protected AVLTree[] buckets;
    protected int size, maxLoad, currentLoad;

    public Hashmap() { this(4); }                 // 16 Buckets
    public Hashmap(int exponent) { init(1 << exponent); }

    protected void init(int newSize) {
        size = Math.max(1, newSize);
        maxLoad = (int)(size * 0.75);
        currentLoad = 0;
        buckets = new AVLTree[size];
        for (int i = 0; i < size; i++) buckets[i] = new AVLTree(new TupleComparator());
    }

    protected static long sdbm(String s) {
        long h = 0;
        for (int i = 0; i < s.length(); i++) h = s.charAt(i) + (h<<6) + (h<<16) - h;
        return h;
    }

    public void put(String key, Object val) {
        if (currentLoad >= maxLoad) resize();

        long h = sdbm(key);
        int idx = (int)(h & (size - 1));
        AVLTree t = buckets[idx];

        Tuple found = (Tuple)t.search(new TupleKey(key));
        if (found != null) { found.val = val; return; }

        t.insert(new Tuple(h, key, val));
        currentLoad++;
    }

    public Object get(String key) {
        long h = sdbm(key);
        int idx = (int)(h & (size - 1));
        Tuple found = (Tuple)buckets[idx].search(new TupleKey(key));
        return found == null ? null : found.val;
    }

    public boolean remove(String key) {
        long h = sdbm(key);
        int idx = (int)(h & (size - 1));
        AVLTree t = buckets[idx];

        Tuple found = (Tuple)t.search(new TupleKey(key));
        if (found == null) return false;

        boolean ok = t.remove(found);
        if (ok) currentLoad--;
        return ok;
    }

    protected void resize() {
        AVLTree[] old = buckets;
        int oldSize = size;

        init(size << 1);

        for (int i = 0; i < oldSize; i++) {
            IFIterator it = old[i].iterator();
            while (it.hasNext()) {
                Tuple e = (Tuple) it.next();
                int idx = (int)(e.hash & (size - 1));
                buckets[idx].insert(e);
                currentLoad++;
            }
        }
    }
}
