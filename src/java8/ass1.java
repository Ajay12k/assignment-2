package java8;

import java.util.*;

public class ass1 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("ajay", "karthik", "tara");
        names.sort((a, b) -> a.compareTo(b)); 
        System.out.println("sorted Names: " + names);
    }
}
