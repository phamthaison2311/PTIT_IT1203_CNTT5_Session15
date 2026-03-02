package Demo_SS15;

import static sun.util.locale.LocaleUtils.isEmpty;
Scanner sc = new Scanner(System.in);

public class MyStack<T> {
    private Object[] stackArray;
    private int top;
    private int capacity;

    public MyStack(int size) {
        this.capacity = size;
        this.top = -1;
        stackArray = new Object[capacity];
    }

    public boolean push(T element) {
        if(top == capacity -1) {
            System.out.println("Stack đầy");
            return false;
        }
        stackArray[++top] = element;
        return true;
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack rỗng");
            return null;
        }
        return (T) stackArray[top--];
    }

    private boolean isEmpty() {
        return top == -1;
    }

    @Override
    public String toString() {
        return "MyStack{" +
                "stackArray=" + Arrays.toString(stackArray) +
                ", top=" + top +
                ", capacity=" + capacity +
                '}';
    }
}
