// Stack (LIFO) using an array. Stores the description of each operation.
public class CustomStack {
    private String[] stack;
    private int top;

    public CustomStack(int capacity) {
        stack = new String[capacity];
        top = -1; // -1 means the stack is empty
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == stack.length - 1; // last index = length - 1
    }

    public void push(String operation) {
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }
        if (operation == null || operation.isBlank()) {
            System.out.println("Invalid operation");
            return;
        }
        top++;
        stack[top] = operation;
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return null;
        }
        String removed = stack[top]; // save the element before deleting it
        stack[top] = null;
        top--;
        return removed;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return null;
        }
        return stack[top];
    }

    public int size() {
        return top + 1;
    }
}