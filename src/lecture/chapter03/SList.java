package lecture.chapter03;

public class SList {
    protected Node head = null; // The head of the list.
    
    protected static class Node { // Single chained nodes - a recursive data structure.
        public Node next = null;		  // Reference to the next node.
        public Object data = null;		  // Reference to the stored data set.
        
        public Node(Object data, Node next) { // Construct a new node by
            this.data = data;		          // storing the data set,
            this.next = next;                 // and refer the next node.
        }
    }

    public void prepend(Object data) { // Store a data set at the beginning of the list.
        head = new Node(data, head);   // Do this by prepending a node to the list.
    }
    
    protected Node search(Node current, IKey key) { // Search for an node by using a key.
        while(current != null && !key.matches(current.data)) {  // Iterate for all nodes 
                                    // in the list but interrupt if the object is found.
            current = current.next; // Not found! Jump to the next node.
        }	
                                    // If found return the object else return null.
        return current;
    }
    
    public Object search(IKey key) {
        Node foundNode = search(head, key);
        
        return foundNode != null ? foundNode.data : null;
    }
    
    protected void removeNextNode(Node prev) { // Remove the next node of the passed one.
        if (prev == null && head != null) {  // Shall we delete the first node?
            head = head.next;                // Yes, thus delete it!
        } else if (prev != null && prev.next != null){ // Is there a node to delete?
            prev.next = prev.next.next;                // Yes, thus delete it!
        }
    }
    
    protected Node searchForPrevNode(Object data) { // Search for the node prior to the
        Node current = head;                      // node storing the passed object.
        Node prev = null;
        
        while(current != null && current.data != data) { // Iterate for all nodes in
            prev = current;                              // the list as long as a node
            current = current.next;                      // stores the passed object.
        }            // Return null if the list is empty or the searched node is head.
        return prev; // Return the last node if the searched node is not in the list.
    }
    
    public void remove(Object data) {        // Remove the node storing the object.
        Node prev = searchForPrevNode(data); // Search for the node prior to the one
                                             // to bee removed.
        removeNextNode(prev); // Remove the desired node next to prev.
    }
    
    private static class SListIterator implements IFIterator { // An iterator for
            // retrieving all data sets of the list. It's a ForwardIterator because 
            // we just can go in forward direction in a single linked list.
        private Node current = null; // Reference to a specific current node.
        
        public SListIterator(Node start) { // Create a new Iterator-Object
            current = start;               // and initialize node to start from.
        }
        
        public boolean hasNext() {  // Is there a further data set in the list?
            return current != null; // If yes return true else return false.
        }
        
        public Object next() {  	    // Fetch the next data set from the list.
            Object data = current.data; // Retrieve the data set from the current node,
            current = current.next;   	// move on to the next node, and
            return data;				// return the data set.
        }
    }
    
    public IFIterator iterator() {      // Create a new Iterator 
        return new SListIterator(head); // and let it start from the head of the list.

    }

    public void append(Object data) {        // Store a data set at the end of the list.
        Node newNode = new Node(data, null); // Create a new node, it will be the new last one.

        if (head == null) {                  // Is the list empty?
            head = newNode;                  // Yes → new node becomes the head.
            return;
        }

        Node current = head;                 // Start at the head,
        while (current.next != null) {       // iterate until the last node is found,
            current = current.next;          // i.e. the node with next == null.
        }

        current.next = newNode;              // Link the last node to the new one.
    }
    public boolean insert(Object prev, Object data) {   // Insert data behind prev
        Node current = head;                            // Start at the head

        while (current != null && current.data != prev) { // Search for the prev node
            current = current.next;
        }

        if (current == null) {      // prev not found
            return false;
        }

        Node newNode = new Node(data, current.next); // Insert behind current
        current.next = newNode;

        return true;                // Insert successful
    }


    public SList searchAll(IKey key) {          // Search all matching data sets
        SList result = new SList();             // New list to store all matches
        Node current = head;                    // Start at head

        while (current != null) {               // Iterate through the whole list
            if (key.matches(current.data)) {    // Found a matching dataset?
                result.prepend(current.data);   // Store it in the result list
            }
            current = current.next;             // Move to next node
        }

        return result;                           // Return list with matches
    }
    public SList telephoneBookEntry(String firstName, String surName) {
        SList result = new SList();
        Node current = head;

        while (current != null) {
            if (current.data instanceof String) {
                String entry = (String) current.data;

                // Prüft, ob der Eintrag sowohl Vorname als auch Nachname enthält
                if (entry.contains(firstName) && entry.contains(surName)) {
                    result.prepend(entry);
                }
            }
            current = current.next;
        }

        return result;
    }

}



