package Stack;

public class ArrayStack<T> {
    private T[] array;
    private int topIdx = -1;
    private int capacity;

    public ArrayStack(int capacity) {
        this.capacity = capacity;
        array = (T[]) new Object[capacity];
    }

    public boolean isFull() {
        return topIdx == capacity - 1;
    }

    public boolean isEmpty() {
        return topIdx == -1;
    }

    public int size() {
        return topIdx + 1;
    }

    public T getTop() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }else {
            return array[topIdx];
        }
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return null;
        }
        T temp = array[topIdx];
        topIdx--;
        return temp;
    }

    public void push(T element) {
        if(isFull()) {
            System.out.println("Stack is full can't push");
        }else {
            topIdx++;
            array[topIdx] = element;
        }
    }
    public void print() {
        System.out.println("Stack now has: ");
        for(int i = 0;  i <= topIdx; i++) {
            System.out.print(array[i] + " ");
        }
    }
}