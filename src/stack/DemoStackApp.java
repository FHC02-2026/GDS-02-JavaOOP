package stack;

public class DemoStackApp {

    static void main() {

        IntStack stack = new IntStack(5);

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);

        System.out.println("stack.peek(5) = " + stack.peek());
        System.out.println("stack.pop(5) = " + stack.pop());
        System.out.println("stack.pop(4) = " + stack.pop());
        System.out.println("stack.pop(3) = " + stack.pop());
        System.out.println("stack.pop(2) = " + stack.pop());
        System.out.println("stack.pop(1) = " + stack.pop());
        System.out.println("stack.pop() leer(-1) = " + stack.pop());


    }
}
