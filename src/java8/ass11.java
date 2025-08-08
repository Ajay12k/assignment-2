package java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class ass11 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anna", "sruthi", "keerthi", "haria", "Aman");

        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<String> endsWitha = s -> s.endsWith("a");

        names.stream()
             .filter(startsWithA.and(endsWitha))
             .forEach(System.out::println);
    }
}
