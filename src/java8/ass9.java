package java8;
import java.util.Arrays;
import java.util.List;

public class ass9{
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.parallelStream().forEach(n -> System.out.println(n * n));
    }
}
