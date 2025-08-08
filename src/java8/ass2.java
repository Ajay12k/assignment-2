package java8;

import java.util.Optional;

public class ass2 {
    public static Optional<Double> divide(double a, double b) {
        return (b == 0) ? Optional.empty() : Optional.of(a / b);
    }

    public static void main(String[] args) {
        Optional<Double> result = divide(10, 0);
        System.out.println(result.isPresent() ? result.get() : "Not Allowed");
    }
}
