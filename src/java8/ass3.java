package java8;

@FunctionalInterface
interface Printer {
    void print(String message);
}

public class ass3 {
    public static void display(Printer p) {
        p.print("Hello, Welcome!");
    }

    public static void main(String[] args) {
        display(msg -> System.out.println(msg)); 
    }
}
