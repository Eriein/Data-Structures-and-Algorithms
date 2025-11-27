package Stack;

public class StackDemo {
    public static void main (String[] args) {
        ArrayStack<Object> stack = new ArrayStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.print();

        System.out.println("\nTop = " + stack.getTop());
        System.out.println("Popped = " + stack.pop());
        System.out.println("Popped = " + stack.pop());
        stack.print();
    }
}
