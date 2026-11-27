// Simple Queue (FIFO) using an array. front = 0, rear = index of the last element.
public class SimpleQueue {
    private ServiceRequest[] queue;
    private int front;
    private int rear;

    public SimpleQueue(int capacity) {
        queue = new ServiceRequest[capacity];
        front = 0;
        rear = -1; // -1 means the queue is empty
    }

    public boolean isEmpty() {
        return rear == -1;
    }

    public boolean isFull() {
        return rear == queue.length - 1;
    }

    public void enqueue(ServiceRequest request) {
        if (isFull()) {
            System.out.println("Error: Queue is full");
            return;
        }
        if (request == null) {
            System.out.println("Error: Invalid request");
            return;
        }
        rear++;
        queue[rear] = request;
        System.out.println("Request added successfully");
    }

    // Remove first request
    public ServiceRequest dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        }
        ServiceRequest removed = queue[front];
        for (int i = front; i < rear; i++) { // shifting
            queue[i] = queue[i + 1];
        }
        queue[rear] = null;
        rear--;
        return removed;
    }

    public ServiceRequest peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        }
        return queue[front];
    }

    public int size() {
        return rear + 1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.println((i + 1) + ". " + queue[i]);
        }
    }
}