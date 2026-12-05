package stack;

public class StringStack {

    private int index;
    private String[] elements;

    public StringStack(int capacity){
        elements = new String[capacity];
        index = -1;
    }

    public boolean isEmpty() {
        if (index == -1)
            return true;
        else
            return false;
    }

    public void push(String element) {
        if (index < elements.length -1) {
            index++;
            elements[index] = element;
        }
    }

    public String pop() {
        if (isEmpty())
            return null;

        String element = elements[index];
        index--;
        return element;
    }

    public String peek() {
        if (isEmpty())
            return null;

        return elements[index];
    }

}
