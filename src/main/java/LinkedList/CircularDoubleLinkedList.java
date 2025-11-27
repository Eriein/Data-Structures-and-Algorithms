package LinkedList;


public class CircularDoubleLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public CircularDoubleLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public static void main(String[] args) {
        CircularDoubleLinkedList myList = new CircularDoubleLinkedList();
        myList.addFirst(616, "Digital Hardware");
        myList.addFirst(512, "Data structures");
        myList.addFirst(444, "OOP2");
        myList.addFirst(707, "OOP2");
        myList.addFirst(121, "OOP1");
        myList.addFirst(333, "Math1");
        myList.addFirst(444, "Physics");
        myList.addFirst(512, "Math2");

        System.out.println("\nDisplay Forward");
        myList.displayForward();

        System.out.println("\nDisplay Backward");
        myList.displayBackward();

        System.out.println("\nFind Node");
        myList.findNode(333);

        System.out.println("\nAdd Last");
        myList.addLast(232, "LAST POSITION");
        myList.displayForward();

        System.out.println("\nAdd at Position");
        myList.addAtPos(1, 122, "New NODE");
        myList.displayForward();

        System.out.println("\nDelete First");
        System.out.println("Deleted Course With ID: " + myList.deleteFirst().getCourseID());
        myList.displayForward();


        System.out.println("\nDelete Last");
        System.out.println("Deleted Course With ID: " + myList.deleteLast().getCourseID());
        myList.displayForward();

        System.out.println("\nDelete Node");
        System.out.println("Deleted Course With ID: " + myList.deleteNode(333).getCourseID());
        myList.displayForward();

        System.out.println("\nFind Duplicate");
        myList.findDuplicate();
    }

    // Access methods
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int firstID() {
        if (size == 0) return -1;
        return head.getCourseID();
    }

    public int lastID() {
        if (size == 0) return -1;
        return tail.getCourseID();
    }

    // Display Methods
    public void displayForward() {
        if (size == 0) {
            System.out.println("There is no data to display");
            return;
        }
        Node<T> current = head;


        do {
            System.out.println("ID: " + current.getCourseID() + " - " + "Course Name: " + current.getCourseName());
            current = current.next;
        } while (current != head);
    }

    public void displayBackward() {
        if (size == 0) {
            System.out.println("There is no data to display");
            return;
        }
        Node<T> current = tail;

        do {
            System.out.println("ID: " + current.getCourseID() + " - " + "Course Name: " + current.getCourseName());
            current = current.prev;
        } while (current != tail);

    }

    public void findNode(int ID) {
        if(size == 0) {
            System.out.println("There is no data to display");
            return;
        }

        Node<T> current = head;
        boolean found = false;
        do {
            if(current.getCourseID() == ID){
                System.out.println("Found Course With ID: " + current.getCourseID() + " - " + "Course Name: " + current.getCourseName());
                found = true;
                break;
            }
            current = current.next;
        }while (current != head);

        if(!found) {
            System.out.println("Node with ID: " + ID + " does not exist");
        }

    }


    //     Addition methods
    public void addFirst(int courseID, String courseName) {
        Node<T> newNode = new Node(courseID, courseName, null, null);
        if (size == 0) {
            head = newNode;
            tail = head;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            head.prev = tail;
            tail.next = head;
        }
        size += 1;
    }

    public void addLast(int courseID, String courseName) {
        Node<T> newNode = new Node(courseID, courseName, null, null);
        if (size == 0) {
            head = newNode;
            tail = head;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
            head.prev = tail;
        }
        size += 1;
    }

    public void addAtPos(int pos, int courseID, String courseName) {
        if (pos <= 1 || size == 0) {
            addFirst(courseID, courseName);
            return;
        }
        if (pos >= size) {
            addLast(courseID, courseName);
            return;
        }
        Node<T> newNode = new Node(courseID, courseName, null, null);
        int count = 1;
        Node<T> current = head;
        do {
            if (count == pos) {
                break;
            }
            count++;
            current = current.next;
        } while (current != head);

        current.prev.next = newNode;
        current.next.prev = newNode;


        newNode.next = current.next;
        newNode.prev = current.prev;
        size++;
    }

    // Deletion Methods
    public Node<T> deleteFirst() {
        if (size == 0) {
            System.out.println("There is no data to delete");
            return null;
        }

        Node<T> data = head;
        if (size == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return data;
    }

    public Node<T> deleteLast() {
        if (size == 0) {
            System.out.println("There is no data to delete");
            return null;
        }
        Node<T> data = tail;
        if (size == 1) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = head;
            head.prev = tail;
        }
        size--;
        return data;
    }

    public Node<T> deleteNode(int ID) {
        if (size == 0) {
            System.out.println("There is no data to delete");
            return null;
        }
        if (ID <= 1) {
            return deleteFirst();
        } else if (ID == size) {
            return deleteLast();
        }

        Node<T> current = head;
        while (current.getCourseID() != ID) {
            if(current.next == head) {
                System.out.println("Value does not exist");
                return null;
            }
            current = current.next;
        }
        Node<T> nodeToDelete = current;
        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
        return nodeToDelete;
    }

    public void reverseInPlace() {
        Node<T> current = head;
        while (current != null) {
            Node<T> temp = current.prev;
            current.prev = current.next;
            current.next = temp;


            current = current.prev;
        }

        Node<T> temp = head;
        head = tail;
        tail = temp;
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

    private static class Node<T> {
        Node<T> prev;
        private int courseID;
        private String courseName;
        private Node<T> next;

        public Node() {
        }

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

        public Node<T> getPrev() {
            return prev;
        }

        public void setPrev(Node<T> prev) {
            this.prev = prev;
        }
    }
}