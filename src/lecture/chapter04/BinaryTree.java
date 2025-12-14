package lecture.chapter04;

import lecture.chapter03.IComparator;
import lib.Queue;
import lecture.chapter03.BTree;
import lecture.chapter03.IKey;
import lecture.chapter03.ReferenceKey;


public class BinaryTree extends BTree {

    protected void breadthFirstAppend(Node newNode) {
        if (root == null) {
            root = newNode;
            return;
        }

        Queue queue = new Queue();
        queue.enqueue(root);

        while (!queue.empty()) {
            Node current = (Node) queue.dequeue();

            if (current.left == null) {
                current.left = newNode;
                newNode.parent = current;
                return;
            }

            if (current.right == null) {
                current.right = newNode;
                newNode.parent = current;
                return;
            }

            queue.enqueue(current.left);
            queue.enqueue(current.right);
        }
    }

    public void insert(Object data) {
        Node newNode = new Node(null, data, null);
        breadthFirstAppend(newNode);
    }

    protected void remove(Node toRemove) {
        if (toRemove == null || root == null) return;

        Queue queue = new Queue();
        queue.enqueue(root);
        Node last = null;

        while (!queue.empty()) {
            last = (Node) queue.dequeue();
            if (last.left != null) queue.enqueue(last.left);
            if (last.right != null) queue.enqueue(last.right);
        }

        if (last == toRemove && last.parent == null) {
            root = null;
            return;
        }

        toRemove.data = last.data;

        if (last.isLeftChild()) {
            last.parent.left = null;
        } else if (last.isRightChild()) {
            last.parent.right = null;
        }
    }

    public void remove(Object data) {
        if (root == null) return;

        IKey key = new ReferenceKey(data);
        Node toRemove = breadthFirstSearch(root, key);
        remove(toRemove);
    }

//    public Node binarySearch(Node current, IKey key) {
//    Node found = null;
//        if (current != null) {
//        if (key.equals(current.data)) {
//            found = current;
//        } else {
//            switch (IComparator.compare(current.data, key)) {
//                case 1:
//                    found = binarySearch(current.left, key);
//                    break;
//                case 0: case-1:
//                    found = binarySearch(current.right, key);
//                    break;
//            }
//        }
//    }
//return found;
//    }
}
