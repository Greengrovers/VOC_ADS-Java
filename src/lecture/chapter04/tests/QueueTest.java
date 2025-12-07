package lecture.chapter04.tests;
import lecture.chapter04.Queue;

public class QueueTest {

    public static void main(String[] args) {

        Queue q = new Queue();

        System.out.println("Queue empty? " + q.empty());   // true

        // Elemente hinzufügen
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");

        System.out.println("Queue empty? " + q.empty());   // false
        System.out.println("Peek: " + q.peek());           // A

        // FIFO testen
        System.out.println("Dequeue: " + q.dequeue());     // A
        System.out.println("Dequeue: " + q.dequeue());     // B

        System.out.println("Peek: " + q.peek());           // C

        System.out.println("Dequeue: " + q.dequeue());     // C

        System.out.println("Queue empty? " + q.empty());   // true

        // Verhalten bei leerer Queue
        System.out.println("Dequeue leer: " + q.dequeue()); // null
        System.out.println("Peek leer: " + q.peek());       // null
    }
}

