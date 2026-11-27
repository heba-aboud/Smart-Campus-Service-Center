// Priority Queue using a sorted array. Priority 1 = highest, so it is always at index 0.
// Equal priority -> the older request stays first (first come, first served).
public class CustomPriorityQueue {
    private ServiceRequest[] queue;
    private int size;

    // constructor
    public CustomPriorityQueue(int capacity) {
        queue = new ServiceRequest[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == queue.length;
    }

    public ServiceRequest peek() {
        if (isEmpty()) {
            System.out.println("Error: Priority queue is empty");
            return null;
        }
        return queue[0];
    }

    public void add(ServiceRequest request) {
        if (isFull()) {
            System.out.println("Error: Priority queue is full");
            return;
        }
        if (request == null) {
            System.out.println("Error: Invalid request");
            return;
        }
        int i = size - 1;
        // '>' only: a request with the same priority is not moved, so the older one
        // stays first
        while (i >= 0 && queue[i].getPriority() > request.getPriority()) {
            queue[i + 1] = queue[i]; // move to the right
            i--;
        }
        queue[i + 1] = request;
        size++;
    }

    public ServiceRequest process() {
        if (isEmpty()) {
            System.out.println("Error: Priority queue is empty");
            return null;
        }
        ServiceRequest removed = queue[0];
        for (int i = 0; i < size - 1; i++) { // move to the left
            queue[i] = queue[i + 1];
        }
        queue[size - 1] = null;
        size--;
        return removed;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Error: Priority queue is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + queue[i]);
        }
    }
}