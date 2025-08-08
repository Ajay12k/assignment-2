package java8;

import java.util.*;

public class ass12 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("fuck", "Anna", "emg", "iwhn");
        names.sort(String::compareTo);
        System.out.println(names);
    }
}
