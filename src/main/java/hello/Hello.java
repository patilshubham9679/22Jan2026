package hello;

public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        if (args.length > 0) {
            System.out.println("Args: ");
            for (String a : args) System.out.println(a);
        }
    }
}
