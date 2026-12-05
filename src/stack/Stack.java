package stack;

public class Stack<T> {

    private int index;
    private T[] elements;

    public Stack(T[] elements) {
        this.elements = elements;
        index = -1;
    }

    public boolean isEmpty() {
        if (index == -1)
            return true;
        else
            return false;
    }

    public void push(T element) {
        index++;
        elements[index] = element;
    }

    public T pop() {
        if (isEmpty())
            return null;

        T element = elements[index];
        index--;
        return element;
    }

    public T peek() {
        if (isEmpty())
            return null;

        return elements[index];
    }


}
