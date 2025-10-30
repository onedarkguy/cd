import java.util.ArrayList;

import java.util.EmptyStackException;

class Stack<T> {

    private ArrayList<T> list = new ArrayList<>();

    // Push

    public void push(T item) {

        list.add(item);

        System.out.println(item + " pushed to stack.");

    }

    // Pop

    public T pop() {

        if (list.isEmpty()) {

            throw new EmptyStackException();

        }

        return list.remove(list.size() - 1);

    }

    // Peek

    public T peek() {

        if (list.isEmpty()) {

            throw new EmptyStackException();

        }

        return list.get(list.size() - 1);

    }

}

public class StackExample {

    public static void main(String[] args) {

        Stack<Integer> intStack = new Stack<>();

        intStack.push(10);

        intStack.push(20);

        intStack.push(30);

        System.out.println("Top element: " + intStack.peek());

        System.out.println("Popped element: " + intStack.pop());

        System.out.println("Top element after pop: " + intStack.peek());

    }

}