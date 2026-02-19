public class GenericStack<E> {
    private E[] element;
    private int size = 0;
    private final int cap = 4;

    public GenericStack() {
        element = (E[]) new Object[cap];
    }

    public static <E> void print(E[] a) {
        for (E e : a) {
            System.out.print(e + " ");
        }
        System.out.println();
    }

    public void resize() {
        E[] newArr = (E[]) new Object[element.length * 2];
        System.arraycopy(element, 0, newArr, 0, size);
        element = newArr;
    }

    public E peek() {
        if (isEmpty()) {
            System.out.println("This Array aint got nothin to eat bruh");
            return null;
        }
        return element[size - 1];
    }

    public E pop() {
        if (isEmpty()) {
            System.out.println("This Array aint got nothin to eat bruh");
            return null;
        }
        E value = element[--size];
        element[size] = null;
        return value;
    }

    public void push(E value) {
        if (size == element.length) {
            System.out.println("This Array too fat");
            resize();
            System.out.println("Now its not");
        }
        element[size++] = value;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
