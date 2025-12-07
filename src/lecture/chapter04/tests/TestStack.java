package lecture.chapter04.tests;
import lecture.chapter04.Stack;

public class TestStack {
    public static void main(String[] args) {

        Stack stack = new Stack();

        System.out.println(" TEST: empty() on new stack");
        System.out.println("Erwartet: true  | Ergebnis: " + stack.empty());
        System.out.println();

        System.out.println("TEST: push()");
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Erwartet: false | Ergebnis: " + stack.empty());
        System.out.println("Oberstes Element (peek): C");
        System.out.println("Ergebnis: " + stack.peek());
        System.out.println();

        System.out.println("TEST: pop()");
        System.out.println("Erwartet: C | Ergebnis: " + stack.pop());
        System.out.println("Erwartet: B | Ergebnis: " + stack.pop());
        System.out.println();

        System.out.println("TEST: peek() nach pop");
        System.out.println("Erwartet: A | Ergebnis: " + stack.peek());
        System.out.println();

        System.out.println("=== TEST: pop bis leer ===");
        System.out.println("Erwartet: A | Ergebnis: " + stack.pop());
        System.out.println("Erwartet: null | Ergebnis: " + stack.pop());
        System.out.println("empty() erwartet: true | Ergebnis: " + stack.empty());
    }
}

