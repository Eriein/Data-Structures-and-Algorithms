package Queue;

class PriorityQueue<T> {
    private class Node {
        private int key;
        private T element;
        private Node next;

        public Node(T value, Node next, int key) {
            this.element = value;
            this.next = next;
            this.key = key;
        }

        public void setNext(Node next) {
            this.next = next;
        }
        public Node getNext() {
            return next;
        }
    }
    private Node front;
    private int size;

    public PriorityQueue() {
        front = null;
        size = 0;
    }

    /*
    Adds a node at the correct position based on priority
    Time Complexity: O(n) a loop and a few constant steps
    */
    public void insert(T value, int key) {
        Node newNode = new Node(value, null, key);
        Node current = front;
        Node prev = null;

        while(current != null && current.key > newNode.key) {
            prev = current;
            current = current.next;
        }
        if(prev == null) {
            front = newNode;
        }else {
            prev.next = newNode;
        }
        newNode.next = current;
        size++;
    }


    /*
    removes the highest priority node and returns its element
    Time Complexity: O(1) just a few constant steps
    */
    public T remove() {
        if(isEmpty()) {
            System.out.println("Underflow queue is Empty");
            return null;
        }else {
            T temp = front.element;
            front = front.next;
            size--;
            return temp;
        }
    }

    /*
    returns wether the queue is empty
    Time Complexity: O(1) just a comparison
    */
    public boolean isEmpty() {
        return size == 0;
    }

    /*
    returns the size of the queue
    Time Complexity: O(1) just one operation
    */
    public int size() {
        return size;
    }

    public void display() {
        Node current = front;
        System.out.println("----Display----");
        while(current != null) {
            System.out.println("key: " + current.key + " value: "+ current.element + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main (String[] args) {
        PriorityQueue<String> myPrioQueu = new PriorityQueue<>();
        myPrioQueu.insert("AA", 10);
        myPrioQueu.insert("AB", 5);
        myPrioQueu.insert("TA", 15);
        myPrioQueu.insert("RT", 1);
        myPrioQueu.insert("HK", 16);
        myPrioQueu.display();

        System.out.println("removed: ");
        System.out.println(myPrioQueu.remove());
        myPrioQueu.display();

        System.out.println("removed: ");
        System.out.println(myPrioQueu.remove());
        myPrioQueu.display();
    }
}