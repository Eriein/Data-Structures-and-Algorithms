
public class QueueApplications {
    public static void main (String[] args) {
        // Task 3 concatenate
        LinkedQueue<Integer> queue1 = new LinkedQueue<>();
        queue1.enqueue(1);
        queue1.enqueue(2);
        queue1.enqueue(3);
        queue1.enqueue(4);
        queue1.enqueue(5);
        queue1.enqueue(6);
        queue1.enqueue(7);
        queue1.enqueue(8);
        queue1.display();

        LinkedQueue<Integer> queue2 = new LinkedQueue<>();
        queue2.enqueue(9);
        queue2.enqueue(10);
        queue2.enqueue(11);
        queue2.enqueue(12);
        queue2.display();


        queue1.concatenate(queue2);
        System.out.println("\nAfter concatenate");
        queue1.display();
    }
}
