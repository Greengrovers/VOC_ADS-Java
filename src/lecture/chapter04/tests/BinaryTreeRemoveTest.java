package lecture.chapter04.tests;

import lecture.chapter03.BTree;
import lecture.chapter03.IKey;
import lecture.chapter03.ReferenceKey;
import lecture.chapter04.BinaryTree;

public class BinaryTreeRemoveTest {




        public static void main(String[] args) {


            BinaryTree tree = new BinaryTree() {

            };

            // Zahlen einfügen
            tree.insert(10);
            tree.insert(20);
            tree.insert(30);
            tree.insert(40);
            tree.insert(50);
            tree.insert(60);

            System.out.print("Baum vor remove: ");
            tree.breadthFirst(d -> System.out.print(d + " "));
            System.out.println();

            // Knoten löschen
            tree.remove(30);
            System.out.print("Baum nach remove(30): ");
            tree.breadthFirst(d -> System.out.print(d + " "));
            System.out.println();

            tree.remove(10);
            System.out.print("Baum nach remove(10): ");
            tree.breadthFirst(d -> System.out.print(d + " "));
            System.out.println();

            tree.remove(60);
            System.out.print("Baum nach remove(60): ");
            tree.breadthFirst(d -> System.out.print(d + " "));
            System.out.println();
        }

    }


