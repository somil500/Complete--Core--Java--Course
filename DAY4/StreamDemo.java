package BASIC_FOUNDATION.DAY4;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String args[]) {
        // feature introduce in java 8
        // process collection of data int a functional and declirative manner
        //SIMPLIYFIED DATA processing
        // embrace fanctional programing
        //improve readabilty nd maintanibility
        //enable easy parallishm
        // how to use stream
        // Source intermedate operation & terminal
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // calculate count of even numbers in list
        //filter
        System.out.println(numbers.stream().filter(x -> x % 2 == 0).count());
        System.out.println(numbers.stream().filter(x -> x % 2 == 0).toList());
        System.out.println(numbers.stream().filter(x->x%2==0).map(x -> x+10).toList());
        System.out.println(numbers.stream().reduce((x,y)->x+y));
        //Map
        List<String> names = Arrays.asList("alice","Bob","akshit","akshra","Balram","Manu");
        Stream<String>stringstream=names.stream().map(x->x.toUpperCase());

        // sorted
        Stream<String>sortedstream=names.stream().sorted();
        Stream<String>sortedbyusingcompraor=names.stream().sorted((a,b)->a.length()-b.length());
        //distinic
      //  names.stream().filter(x->x.startsWith("A")).count();
        System.out.println( names.stream().filter(x->x.startsWith("A")).distinct().count());


    }
}