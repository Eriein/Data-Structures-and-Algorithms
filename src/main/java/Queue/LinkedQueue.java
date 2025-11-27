
class LinkedQueue<T> {
    private class Node {
        private T element;
        private Node next;

        public Node(T value, Node next) {
            this.element = value;
            this.next = next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
        public Node getNext() {
            return next;
        }
    }
    private Node front;
    private Node rear;
    private int size;

    public LinkedQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    /*
    Adds a node at the end
    Time Complexity: O(1)
    */
    public void enqueue(T value) {
        Node newNode = new Node(value, null);
        if(isEmpty()) {
            front = newNode;
            rear = newNode;
        }else {
            rear.next = newNode;
            rear = rear.next;
        }
        size++;
    }
    /*
    removes a node from the begining and returns its element
    Time Complexity: O(1) only a few constant operations
    */
    public T dequeue() {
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
    returns the node at the front/begining
    Time Complexity: O(1) only one operation
    */
    public Node getFront() {
        if(isEmpty()) {
            System.out.println("Underflow queue is Empty");
            return null;
        }else {
           return front;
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


    /*
    Prints all the elements
    Time Complexity: O(n) a loop
    */
    public void display() {
        Node current = front; // start from the front
        System.out.println("----Display----");
        while(current != null) {
            System.out.print(current.element + " ");
            current = current.next;
        }
        System.out.println();
    }
    /*
    Concatenates two list using the front
    Time Complexity: O(n) loop and a few constant steps
    */
    public void concatenate(LinkedQueue<T> queue2) {
        Node current1 = rear;
        Node current2 = queue2.getFront();

        while(current2 != null) {
            current1.next = current2;// point to the other node
            current1 = current1.next;// advance to it

            current2 = current2.next;// queue2 continues to its next
        }
    }


    public static void main (String[] args) {
        // Tests
        LinkedQueue<Integer> myQueue = new LinkedQueue<>();
        myQueue.enqueue(10);
        myQueue.enqueue(20);
        myQueue.enqueue(30);
        myQueue.enqueue(40);
        myQueue.enqueue(50);
        myQueue.display();

        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.display();

        myQueue.enqueue(540);
        myQueue.enqueue(740);
        myQueue.display();

        System.out.println(myQueue.getFront().element);
    }
}