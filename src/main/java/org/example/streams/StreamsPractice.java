package org.example.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsPractice {
    public static void main(String[] args) {
        List<Integer> list = Stream.of(1,2,4,7,9,3,4,5,6,7,9).distinct().sorted()
                .collect(Collectors.toList());
        List<String> str = List.of(
                "Shreedhar",
                "Prajwal",
                "Pramod",
                "Chethan",
                "Sharath",
                "Akash",
                "Siddhartha",
                "Pradeep",
                "Gouthami"
                ,  "Shreedhar",
                "Prajwal",
                "Pramod"
        );
        //list.forEach(System.out::println);

       // list.stream().filter(n->n%2==0).forEach(System.out::println);
//
//        str.stream().filter(s->s.startsWith("S")).forEach(System.out::println);
//        str.stream().map(s->s.toUpperCase()).forEach(System.out::println);

//        String longetStr =  str.stream().max(Comparator.comparing(String::length)).orElse("list is empty");
//        System.out.println(longetStr);
        //str.stream().filter(s->s.length()>6).forEach(System.out::println);
        // str.stream().filter(s->s.contains("r")).forEach(System.out::println);
//         str.stream().filter(s->s.endsWith("a")).forEach(System.out::println);
//        String str1 = str.stream().collect(Collectors.joining(","));
//        System.out.println(str1);
//        str.stream().collect(Collectors.groupingBy(s->s.charAt(0))).forEach(
//                (k,v)->System.out.println(k+" " +v)
//
////        );
//        str.stream().filter(s->s.length()>6)
//                .sorted(Comparator.comparingInt(String::length))
//                .forEach(System.out::println);

        String sentence ="I am Shreedhara I am Shreedhara";

//        str.stream().collect(Collectors.groupingBy(name->name,Collectors.counting())).forEach((k,v)->System.out.println(k+" "+v));
          Arrays.asList(sentence.split(" ")).stream().collect(Collectors.groupingBy(name->name,Collectors.counting())).forEach((k,v)->System.out.println(k+" "+v));



    }
}
