package lecture.chapter04.tests;
import lecture.chapter04.BinaryTree;

public class BinaryTreeTest {

        public static void main(String[] args) {

            BinaryTree tree = new BinaryTree();

            // Einfügen der Daten
            tree.insert("A");
            tree.insert("B");
            tree.insert("C");
            tree.insert("D");
            tree.insert("E");
            tree.insert("F");

            // Erwarteter Baum (Level Order):

            //              A
            //           /     \
            //         B         C
            //       /   \     /
            //     D     E   F

            System.out.println("Breadth-First Traversal:");
            tree.breadthFirst(data -> System.out.print(data + " "));
            // Erwartete Ausgabe:  A B C D E F
            System.out.println();

            // Prüfen einzelner Knoten
            System.out.println("Root: " + tree.root.data);                    // A
            System.out.println("Root.left: " + tree.root.left.data);          // B
            System.out.println("Root.right: " + tree.root.right.data);        // C
            System.out.println("B.left: " + tree.root.left.left.data);        // D
            System.out.println("B.right: " + tree.root.left.right.data);      // E
            System.out.println("C.left: " + tree.root.right.left.data);       // F
            System.out.println("C.right: " + tree.root.right.right);          // null

            // Höhe testen
            System.out.println("Tree height: " + tree.height());              // Erwartet: 3
        }
    }


