package lecture.chapter05;

import lecture.chapter04.BinaryTree;
import java.util.ArrayDeque;

public class heap extends BinaryTree {

    @Override
    public void insert(Object data) {
        Node newNode = new Node(null, data, null);
        breadthFirstAppend(newNode);
        upHeap(newNode);
    }

    protected void upHeap(Node leaf) {
        if (leaf == null) return;

        Node current = leaf;
        while (current.parent != null && compare(current.data, current.parent.data) < 0) {
            Object tmp = current.data;
            current.data = current.parent.data;
            current.parent.data = tmp;
            current = current.parent;
        }
    }


    protected Node heapSearch(Node current, Object key) {
        if (current == null) return null;

        if ((current.data == null && key == null) ||
                (current.data != null && current.data.equals(key))) {
            return current;
        }

        Node found = heapSearch(current.left, key);
        if (found != null) return found;

        return heapSearch(current.right, key);
    }

    public Object heapSearch(Object key) {
        Node n = heapSearch(root, key);
        return (n == null) ? null : n.data;
    }


    protected void downHeap(Node node) {
        if (node == null) return;

        Node current = node;

        while (true) {
            Node left = current.left;
            Node right = current.right;

            // keine Kinder -> fertig
            if (left == null && right == null) break;

            // kleineres Kind wählen
            Node smaller;
            if (right == null) smaller = left;
            else if (left == null) smaller = right;
            else smaller = (compare(left.data, right.data) <= 0) ? left : right;

            // Heap ok?
            if (compare(current.data, smaller.data) <= 0) break;

            // tauschen
            Object tmp = current.data;
            current.data = smaller.data;
            smaller.data = tmp;

            current = smaller;
        }
    }



    public void remove(Object data) {
        if (root == null) return;

        Node target = heapSearch(root, data);
        if (target == null) return;

        Node last = getLastNode();
        if (last == null) return;


        if (target == last) {
            deleteLeaf(last);
            return;
        }


        target.data = last.data;


        deleteLeaf(last);

        if (target.parent != null && compare(target.data, target.parent.data) < 0) {
            upHeap(target);
        } else {
            downHeap(target);
        }
    }


    protected Node getLastNode() {
        ArrayDeque<Node> q = new ArrayDeque<>();
        q.add(root);

        Node last = null;
        while (!q.isEmpty()) {
            last = q.remove();
            if (last.left != null) q.add(last.left);
            if (last.right != null) q.add(last.right);
        }
        return last;
    }


    protected void deleteLeaf(Node leaf) {
        if (leaf == root) {
            root = null;
            return;
        }

        Node p = leaf.parent;
        if (p.left == leaf) p.left = null;
        else if (p.right == leaf) p.right = null;

        leaf.parent = null;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private int compare(Object a, Object b) {
        return ((Comparable) a).compareTo(b);
    }
}
