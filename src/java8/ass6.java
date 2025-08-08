package java8;

import java.util.*;

public class ass6 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Charlie", "John", "Alexander", "David");
        long count = names.stream()
                          .filter(name -> name.length() > 5)
                          .count();
        System.out.println("Names longer than 5 characters: " + count);
    }
}
