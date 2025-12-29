package lecture.chapter06;


import lecture.chapter03.DList;

    public class prorityQueue {

        private static class Entry {
            Object data;
            int priority;

            Entry(Object data, int priority) {
                this.data = data;
                this.priority = priority;
            }
        }

        private DList list = new DList();

        // fügt nach Priorität sortiert ein (FIFO bei gleicher Priorität)
        public void insert(Object data, int priority) {
            Entry neu = new Entry(data, priority);
            DList tmp = new DList();
            boolean eingefuegt = false;

            while (list.head != null) {
                Entry cur = (Entry) list.removeFirst();

                // kleinere Zahl = höhere Priorität
                if (!eingefuegt && cur.priority > priority) {
                    tmp.append(neu);
                    eingefuegt = true;
                }
                tmp.append(cur);
            }

            if (!eingefuegt) {
                tmp.append(neu);
            }

            list = tmp;
        }

        // liefert & entfernt das Element mit höchster Priorität
        public Object extractMin() {
            if (list.head == null) return null;
            Entry e = (Entry) list.removeFirst();
            return e.data;
        }

        public boolean empty() {
            return list.head == null;
        }
    }



