package lecture.chapter04;
import lecture.chapter03.DList;
public class Queue {

        private DList list = new DList();

        // Objekt hinten anstellen (enqueue)
        public void enqueue(Object data) {
            list.append(data);
        }

        // Vorderstes Objekt liefern und entfernen (dequeue)
        public Object dequeue() {
            return list.removeFirst();
        }

        // Vorderstes Objekt anschauen, aber nicht entfernen
        public Object peek() {
            return (list.head == null) ? null : list.head.data;
        }

        // Prüfen, ob die Queue leer ist
        public boolean empty() {
            return list.head == null;
        }
    }



