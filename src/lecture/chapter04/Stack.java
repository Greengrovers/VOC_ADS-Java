package lecture.chapter04;

import lecture.chapter03.SList;

public class Stack {

    private SList list = new SList();

    public void push(Object data) {
        list.prepend(data);   // oben auf den Stapel legen
    }

    public Object pop() {
        if (empty()) {
            return null; // oder Exception
        }
        Object data = list.head.data;
        list.removeNextNode(null); // entfernt den head
        return data;
    }

    public Object peek() {
        return empty() ? null : list.head.data;
    }

    public boolean empty() {
        return list.head == null;
    }
}

