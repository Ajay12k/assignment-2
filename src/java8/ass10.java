package java8;

import java.util.*;
import java.util.stream.Collectors;

public class ass10 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("ajay", "Anna", "ajay", "cam", "Anna");
        Map<String, Long> freqMap = names.stream()
                .collect(Collectors.groupingBy(name -> name, Collectors.counting()));
        System.out.println(freqMap);
    }
}
