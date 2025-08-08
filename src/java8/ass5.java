package java8;

import java.util.*;
import java.util.stream.Collectors;

public class ass5 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("ajay", "mahesh", "allu");
        List<String> aNames = names.stream()
                                   .filter(name -> name.startsWith("A"))
                                   .collect(Collectors.toList());
        System.out.println("Names starting with A: " + aNames);
    }
}
