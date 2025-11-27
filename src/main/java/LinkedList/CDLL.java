package LinkedList;


public class CDLL<T> {

    private static class Node<T> {
        private int courseID;
        private String courseName;
        private Node<T> next;
        Node<T> prev;

        public Node(){}

        public Node(int courseID, String courseName, Node<T> next, Node<T> prev) {
            this(courseID, courseName);
            this.next = next;
            this.prev = prev;
        }

        public Node(int courseID, String courseName) {
            this.courseID = courseID;
            this.courseName = courseName;
        }

        public int getCourseID() {
            return courseID;
        }

        public void setCourseID(int courseID) {
            this.courseID = courseID;
        }

        public String getCourseName() {
            return courseName;
        }

        public void setCourseName(String courseName) {
            this.courseName = courseName;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }

        public void setPrev(Node<T> prev) {
            this.prev = prev;
        }

        public Node<T> getPrev() {
            return prev;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public CDLL() {
        head = null;
        tail = null;
        size = 0;
    }

    // Access methods
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int firstID() {
        if(size == 0) return -1;
        return head.getCourseID();
    }

    public int lastID() {
        if(size == 0) return -1;
        return tail.getCourseID();
    }
    // Display Methods
    public void displayForward() {
        if(size == 0) {
            System.out.println("There is no data to display");
            return;
        }
        Node<T> current = head;

        do {
            System.out.print(current.getCourseID() + " ");
            current = current.next;
        }while(current != head);
    }

    public void displayBackward() {
        if(size == 0) {
            System.out.println("There is no data to display");
            return;
        }
        Node<T> current = tail;

        do {
            System.out.print(current.getCourseID() + " ");
            current = current.prev;
        }while(current != tail);
    }

    public void shiftByOne() {
        head = head.next;
        tail = tail.prev;
    }


    //     Addition methods
    public void addFirst(int courseID, String courseName) {
        Node<T> newNode = new Node(courseID, courseName, null, null);
        if(size == 0) {
            head = newNode;
            tail = head;
        }else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            head.prev = tail;
            tail.next = head;
        }
        size += 1;
    }

    public void addLast(int courseID, String courseName) {
        if(size == 0) {
            addFirst(courseID, courseName);
            return;
        }
        Node<T> newNode = new Node(courseID, courseName, null, null);
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
        size += 1;
    }




    public void findDuplicate() {
        if (head == null) {
            System.out.println("There is no data");
            return;
        }

        Node<T> current = head;
        do {
            boolean isDuplicate = false;
            Node<T> next = current.next;

            while (next != head) { // Loop until we circle back to head
                if (next.getCourseID() == current.getCourseID()) {
                    if (!isDuplicate) {
                        System.out.print("Duplicate ID: " + current.getCourseID() + " for courses: " + current.getCourseName());
                        isDuplicate = true;
                    }
                    System.out.print(", " + next.getCourseName());
                }
                next = next.next;
            }

            if (isDuplicate) {
                System.out.println();
            }

            current = current.next;
        } while (current != head); // stop when we reach the end
    }

    public static void main(String[] args) {
        CDLL myList = new CDLL();
        myList.addFirst(616, "Digital Hardware");
        myList.addFirst(512, "Data structures");
        myList.addFirst(707, "OOP2");
        myList.addFirst(512, "Im duplicate ID");
        myList.addFirst(121, "OOP1");
        myList.addFirst(333, "Math1");
        myList.addFirst(121, "Duplicate ID here");
        myList.addFirst(444, "Physics");


        System.out.println("All Nodes: ");
        myList.displayBackward();
        System.out.println("\nDuplicates: ");
        myList.findDuplicate();
        System.out.println();

        System.out.println("Initial List: ");
        System.out.println("Forward: ");
        myList.displayForward();
        System.out.println("\nBackward: ");
        myList.displayBackward();

        System.out.println("\n\nAfter Shift: ");
        myList.shiftByOne();

        System.out.println("Forward: ");
        myList.displayForward();
        System.out.println("\nBackward: ");
        myList.displayBackward();



    }
}
