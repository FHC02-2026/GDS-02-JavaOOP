package stack;

public class IntStack {

    private int index;
    private int[] elements;

    public IntStack(int capacity){
        elements = new int[capacity];
        index = -1;
    }

    public boolean isEmpty() {
        if (index == -1)
            return true;
        else
            return false;
    }

    public void push(int element) {
        if (index < elements.length -1) {
            index++;
            elements[index] = element;
        }
    }

    public int pop() {
        if (isEmpty())
            return -1;

        int element = elements[index];
        index--;
        return element;
    }

    public int peek() {
        if (isEmpty())
            return -1;

        return elements[index];
    }

}
