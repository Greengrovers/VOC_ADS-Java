package lecture.chapter07;

public class HashmapLinear extends Hashmap {

    private enum State {EMPTY, OCCUPIED, DELETED}

    private Tuple[] table;
    private State[] state;

    public HashmapLinear() {
        this(4);
    }

    public HashmapLinear(int exponent) {
        initLinear(1 << exponent);
    }

    private void initLinear(int newSize) {
        size = Math.max(1, newSize);
        maxLoad = (int) (size * 0.75);
        currentLoad = 0;

        table = new Tuple[size];
        state = new State[size];
        for (int i = 0; i < size; i++) state[i] = State.EMPTY;
    }

    @Override
    public void put(String key, Object val) {
        if (currentLoad >= maxLoad) resize();

        long h = sdbm(key);
        int mask = size - 1;
        int i = (int) (h & mask);

        while (state[i] != State.EMPTY) {
            if (state[i] == State.OCCUPIED && table[i].key.equals(key)) {
                table[i].val = val;
                return;
            }
            i = (i + 1) & mask;
        }

        table[i] = new Tuple(h, key, val);
        state[i] = State.OCCUPIED;
        currentLoad++;
    }

    @Override
    public Object get(String key) {
        int mask = size - 1;
        int i = (int) (sdbm(key) & mask);

        while (state[i] != State.EMPTY) {
            if (state[i] == State.OCCUPIED && table[i].key.equals(key))
                return table[i].val;
            i = (i + 1) & mask;
        }
        return null;
    }

    @Override
    public boolean remove(String key) {
        int mask = size - 1;
        int i = (int) (sdbm(key) & mask);

        while (state[i] != State.EMPTY) {
            if (state[i] == State.OCCUPIED && table[i].key.equals(key)) {
                state[i] = State.DELETED;   // Tombstone
                table[i] = null;
                currentLoad--;
                return true;
            }
            i = (i + 1) & mask;
        }
        return false;
    }

    @Override
    protected void resize() {
        Tuple[] oldT = table;
        State[] oldS = state;
        int oldSize = size;

        initLinear(size << 1);

        for (int i = 0; i < oldSize; i++) {
            if (oldS[i] == State.OCCUPIED) {
                Tuple t = oldT[i];
                put(t.key, t.val);
            }
        }
    }
}

