class StackOverflowException extends Exception {
    public StackOverflowException(String message) {
        super(message);
    }
}

class StackUnderflowException extends Exception {
    public StackUnderflowException(String message) {
        super(message);
    }
}

public class StackCustomException {
    private int[] stackArray;
    private int top;

    public StackCustomException(int size) {
        stackArray = new int[size];
        top = -1;
    }

    public void push(int element) throws StackOverflowException {
        if (top == stackArray.length - 1) {
            throw new StackOverflowException("Stack overflow: Cannot push " + element + ", stack is full.");
        }
        stackArray[++top] = element;
        System.out.println(element + " pushed to stack.");
    }

    public int pop() throws StackUnderflowException {
        if (top == -1) {
            throw new StackUnderflowException("Stack underflow: Cannot pop, stack is empty.");
        }
        int poppedElement = stackArray[top--];
        System.out.println(poppedElement + " popped from stack.");
        return poppedElement;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == stackArray.length - 1;
    }

    public static void main(String[] args) {
        StackCustomException stack = new StackCustomException(3);
        try {
            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.push(40);
        } catch (StackOverflowException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Popped element: " + stack.pop());
            System.out.println("Popped element: " + stack.pop());
            System.out.println("Popped element: " + stack.pop());
            System.out.println("Popped element: " + stack.pop());
        } catch (StackUnderflowException e) {
            System.out.println(e.getMessage());
        }
    }
}
