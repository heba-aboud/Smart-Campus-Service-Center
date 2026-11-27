// Deque (double-ended queue) using a circular array.
public class CustomDeque {
    private ServiceRequest[] deque;
    private int front;
    private int rear;
    private int size;

    // constructor
    public CustomDeque(int capacity) {
        deque = new ServiceRequest[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == deque.length;
    }

    public void addRear(ServiceRequest request) {
        if (isFull() || request == null) {
            System.out.println("Error: Deque is full or request is invalid");
            return;
        }
        if (size == 0) {
            front = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % deque.length;
        }
        deque[rear] = request;
        size++;
    }

    public void addFront(ServiceRequest request) {
        if (isFull() || request == null) {
            System.out.println("Error: Deque is full or request is invalid");
            return;
        }
        if (size == 0) {
            front = 0;
            rear = 0;
        } else {
            front = (front - 1 + deque.length) % deque.length; // + length avoids a negative index
        }
        deque[front] = request;
        size++;
    }

    public ServiceRequest removeFront() {
        if (isEmpty()) {
            System.out.println("Error: Deque is empty");
            return null;
        }
        ServiceRequest removed = deque[front];
        deque[front] = null;
        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            front = (front + 1) % deque.length;
        }
        size--;
        return removed;
    }

    public ServiceRequest removeRear() {
        if (isEmpty()) {
            System.out.println("Error: Deque is empty");
            return null;
        }
        ServiceRequest removed = deque[rear];
        deque[rear] = null;
        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + deque.length) % deque.length;
        }
        size--;
        return removed;
    }

    public ServiceRequest peekFront() {
        if (isEmpty()) {
            System.out.println("Error: Deque is empty");
            return null;
        }
        return deque[front];
    }

    public ServiceRequest peekRear() {
        if (isEmpty()) {
            System.out.println("Error: Deque is empty");
            return null;
        }
        return deque[rear];
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Error: Deque is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % deque.length; // real position in the circular array
            System.out.println((i + 1) + ". " + deque[index]);
        }
    }
}