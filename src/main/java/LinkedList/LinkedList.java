package LinkedList;

public class LinkedList<T> {
    private static class Node<T> {
        private T data;
        private Node<T> next;
        
        public Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
        
        public T getData() {
            return data;
        }
        
        public void setData(T data) {
            this.data = data;
        }
        
        public Node<T> getNext() {
            return next;
        }
        
        public void setNext(Node<T> next) {
            this.next = next;
        }
    }
    private static class Person {
        private String name;
        private String address;
        
        public Person() {
            
        }
        
        public Person(String name, String address) {
            this.name = name;
            this.address = address;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        public String getName() {
            return name;
        }
        
        public void setAddress(String address) {
            this.address = address;
        }
        
        public String getAddress() {
            return address;
        }

        @Override
        public String toString() {
            return "Person{" + "name=" + name + ", address=" + address + '}';
        }
        
        
    }
    private Node<T> head;
    private Node<T> tail;
    private int size;
    
    public LinkedList() {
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
    
    public T first() {
        if(size == 0) return null;
        return head.getData();
    }
    
    public T last() {
        if(size == 0) return null;
        return tail.getData();
    }
    
    public void display() {
        if(size == 0) {
            System.out.println("There is no data to display");
            return;
        }
        Node<T> current = head;
        
        System.out.println("\n------------DATA------------\n");
        while(current != null) {
            System.out.println(current.getData());
            current = current.next;
        }
    }
    
    public void findNode(T element) {
        Node<T> current = head;
        int position = 0;
        while(current != null) {
            if(current.getData() == element) {
                System.out.println("Found at position: " + position);
                break;
            }
            position = position + 1;
            current = current.next;
        }
    }
    
    
    
    // Update methods
    public void addFirst(T element) {
        Node<T> newNode = new Node(element, null);
        newNode.next = head;
        head = newNode;
        if(size == 0) tail = head;
        size += 1;
    }
    
    public void addLast(T element) {
        if(size == 0) {
            addFirst(element);
            return;
        }
        Node<T> newNode = new Node(element, null);
        tail.next = newNode;
        tail = newNode;
        size += 1;
    }
    
    public void addNode(T element, int position) {
        if(position <= 1 || size == 0) {
            addFirst(element);
            return;
        }
        Node<T> newNode = new Node(element, null);
        int count = 1;
        Node<T> current = head;
        while(current.next != null) {
            if(position - 1 == count) {
                break;
            }
            count++;
            current = current.next;
        }
        
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }
    
    
    
    public void removeFirst() {
        if(size == 0) {
            System.out.println("List is empty");
            return;
        }
        
        if(size == 1) {
            head = null;
            tail = null;
        }else {
            head = head.next;
        }
        size--;
        System.out.println("First node deleted");
    }
    
    public void deleteLast() {
        if(size == 0) {
            System.out.println("List is empty");
            return;
        }
        
        if(size == 1) {
            head = null;
            tail = null;
        }else {
            Node<T> current = head;
            while(current.next != tail) {
                current = current.next;
            }
            tail = current;
            current.next = null;
        }
        size--;
    }
    
    public void removeNode(T element) {
        if (head.data == element) {
            removeFirst();
            return;
        }
        Node<T> current = head;
        Node<T> previous = head;
        while (current.data != element) {
            if (current.next == null) {
                System.out.println("Value doesn't exist");
                break;
            }
            previous = current;
            current = current.next;
        }
        previous.next = current.next;
        if(current.next == null) {
            tail = previous;
        }
        System.out.println("Node was deleted");
        size--;
    }

    
    public static void main(String[] args) {
        LinkedList myList = new LinkedList();
        Person person1 = new Person("Erick1", "address1");
        Person person2 = new Person("Erick2", "address2");
        Person person3 = new Person("Erick3", "address3");
        Person person4 = new Person("Erick4", "address4");
        Person person5 = new Person("Erick5", "address5");
        
        Person person6 = new Person("Erick6", "Address6");
        myList.addLast(person4);
        myList.addLast(person5);
        myList.addLast(person6);
        
        
        myList.addFirst(person1);
        myList.addLast(person2);
        myList.addNode(person3, 2);
        myList.removeFirst();
        myList.findNode(person3);
        myList.removeNode(person3);
        myList.display();
    }
}
