import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    static CustomStack history = new CustomStack(100);
    static SimpleQueue normalQueue = new SimpleQueue(100);
    static CustomPriorityQueue priorityQueue = new CustomPriorityQueue(100);
    static CustomDeque deque = new CustomDeque(10);

    static int nextRequestID = 202601;
    static int processedNormal = 0;
    static int processedPriority = 0;

    // Reads a line safely (stops the program if the input is closed)
    private static String readLine() {
        if (!input.hasNextLine()) {
            System.out.println("\nInput closed. Goodbye!");
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    // Reads an integer; returns -1 if the user did not enter a valid number
    private static int readInt(String message) {
        System.out.print(message);
        try {
            return Integer.parseInt(readLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Creates a ServiceRequest object from the user's data. Returns null if the data is invalid.
    private static ServiceRequest createRequest(int priority) {
        int id = nextRequestID++;
        System.out.print("Enter Student Name: ");
        String name = readLine();
        System.out.print("Enter Service Type: ");
        String type = readLine();
        System.out.print("Enter Description: ");
        String description = readLine();
        if (name.isBlank() || type.isBlank() || description.isBlank()) {
            System.out.println("Error: all fields are required");
            nextRequestID--;
            return null;
        }
        return new ServiceRequest(id, name, type, priority, description);
    }

    // 1) Add Normal Request
    private static void addNormalRequest() {
        if (normalQueue.isFull()) {
            System.out.println("Error: Queue is full");
            return;
        }
        ServiceRequest request = createRequest(0);
        if (request != null) {
            int oldSize = normalQueue.size();
            normalQueue.enqueue(request);
            if (normalQueue.size() > oldSize) {          // enqueue is void, so we check the size
                history.push("Added normal request " + request.getRequestID());
                System.out.println("Done");
            }
        }
    }

    // 2) Process Normal Request (FIFO)
    private static void processNormalRequest() {
        ServiceRequest request = normalQueue.dequeue();
        if (request != null) {
            processedNormal++;
            history.push("Processed normal request " + request.getRequestID());
            System.out.println("Processed: " + request);
        }
    }

    // 3) Display Normal Requests
    private static void displayNormalRequests() {
        System.out.println("--- Normal Requests ---");
        normalQueue.display();
        System.out.println("Waiting requests: " + normalQueue.size());
        if (!normalQueue.isEmpty()) {
            System.out.println("Next request: " + normalQueue.peek());
        }
    }

    // 4) Add Priority Request
    private static void addPriorityRequest() {
        if (priorityQueue.isFull()) {
            System.out.println("Error: Priority queue is full");
            return;
        }
        int priority = readInt("Enter Priority (1 = highest, 5 = lowest): ");
        if (priority < 1 || priority > 5) {
            System.out.println("Error: priority must be a number from 1 to 5");
            return;
        }
        ServiceRequest request = createRequest(priority);
        if (request != null) {
            int oldSize = priorityQueue.size();
            priorityQueue.add(request);
            if (priorityQueue.size() > oldSize) {
                history.push("Added priority request " + request.getRequestID() + " (priority " + priority + ")");
                System.out.println("Done");
            }
        }
    }

    // 5) Process Priority Request
    private static void processPriorityRequest() {
        System.out.println("(Priority 1 = highest. Same priority -> first come, first served)");
        System.out.println("1. Process next request");
        System.out.println("2. Show next request");
        System.out.println("3. Display all priority requests");
        System.out.println("0. Back");
        int choice = readInt("Choose: ");
        if (choice == 1) {
            ServiceRequest request = priorityQueue.process();
            if (request != null) {
                processedPriority++;
                history.push("Processed priority request " + request.getRequestID());
                System.out.println("Processed: " + request);
            }
        } else if (choice == 2) {
            ServiceRequest request = priorityQueue.peek();
            if (request != null) {
                System.out.println("Next request: " + request);
            }
        } else if (choice == 3) {
            System.out.println("--- Priority Requests ---");
            priorityQueue.display();
            System.out.println("Waiting requests: " + priorityQueue.size());
        } else if (choice != 0) {
            System.out.println("Error: invalid choice");
        }
    }

    // 6) Manage Deque
    private static void manageDeque() {
        System.out.println("1. Add to front");
        System.out.println("2. Add to rear");
        System.out.println("3. Remove from front");
        System.out.println("4. Remove from rear");
        System.out.println("5. Show first and last");
        System.out.println("6. Display all and size");
        System.out.println("0. Back");
        int choice = readInt("Choose: ");
        if (choice == 1 || choice == 2) {
            if (deque.isFull()) {
                System.out.println("Error: Deque is full");
                return;
            }
            ServiceRequest request = createRequest(0);
            if (request != null) {
                int oldSize = deque.size();
                if (choice == 1) {
                    deque.addFront(request);
                } else {
                    deque.addRear(request);
                }
                if (deque.size() > oldSize) {
                    history.push("Deque: added request " + request.getRequestID() + (choice == 1 ? " to front" : " to rear"));
                    System.out.println("Done");
                }
            }
        } else if (choice == 3 || choice == 4) {
            ServiceRequest removed = (choice == 3) ? deque.removeFront() : deque.removeRear();
            if (removed != null) {
                history.push("Deque: removed request " + removed.getRequestID() + (choice == 3 ? " from front" : " from rear"));
                System.out.println("Removed: " + removed);
            }
        } else if (choice == 5) {
            if (deque.isEmpty()) {
                System.out.println("Error: Deque is empty");
                return;
            }
            System.out.println("First: " + deque.peekFront());
            System.out.println("Last : " + deque.peekRear());
        } else if (choice == 6) {
            System.out.println("--- Deque ---");
            deque.display();
            System.out.println("Size: " + deque.size());
        } else if (choice != 0) {
            System.out.println("Error: invalid choice");
        }
    }

    // 7) Undo Last Operation
    private static void undoLastOperation() {
        String last = history.pop();
        if (last != null) {
            System.out.println("Undone: " + last);
        }
    }

    // 8) Display Last Operation
    private static void displayLastOperation() {
        String last = history.peek();
        if (last != null) {
            System.out.println("Last operation: " + last);
        }
    }

    // 9) Display System Statistics
    private static void displayStatistics() {
        System.out.println("--- System Statistics ---");
        System.out.println("Normal requests waiting  : " + normalQueue.size());
        System.out.println("Priority requests waiting: " + priorityQueue.size());
        System.out.println("Deque size               : " + deque.size());
        System.out.println("Operations in history    : " + history.size());
        System.out.println("Processed normal         : " + processedNormal);
        System.out.println("Processed priority       : " + processedPriority);
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n======= CAMPUS SERVICE CENTER =======");
            System.out.println("1. Add New Normal Request");
            System.out.println("2. Process Normal Request");
            System.out.println("3. Display Normal Requests");
            System.out.println("4. Add Priority Request");
            System.out.println("5. Process Priority Request");
            System.out.println("6. Manage Deque");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Display Last Operation");
            System.out.println("9. Display System Statistics");
            System.out.println("0. Exit");
            choice = readInt("Choose: ");
            switch (choice) {
                case 1: addNormalRequest(); break;
                case 2: processNormalRequest(); break;
                case 3: displayNormalRequests(); break;
                case 4: addPriorityRequest(); break;
                case 5: processPriorityRequest(); break;
                case 6: manageDeque(); break;
                case 7: undoLastOperation(); break;
                case 8: displayLastOperation(); break;
                case 9: displayStatistics(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Error: invalid choice, enter a number from 0 to 9");
            }
        } while (choice != 0);
    }
}