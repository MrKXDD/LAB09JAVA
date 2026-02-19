public class GenericTest {
    public static void main(String[] args) {
        GenericStack<String> stack = new GenericStack<String>();
        stack.push("tom");
        stack.push("george");
        stack.push("peter");
        System.out.println(stack.getSize());
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}
