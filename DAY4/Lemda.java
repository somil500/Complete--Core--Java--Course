package BASIC_FOUNDATION.DAY4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

@FunctionalInterface
interface operation{
 int fun(int a,int b);

}



public class Lemda
{
    public static void main(String args[]){
        //Lemda expression
       operation sum= (a,b)-> a+b;
       operation sub= (a,b)->a-b;
       operation min= (a,b)-> {
           if(a<b)return a;return b;};
        operation max= (a,b)-> {
            if(a<b)return b;return a;};
        System.out.println(sub.fun(10,2));
        System.out.println(sum.fun(10,2));
        System.out.println(max.fun(10,2));
        System.out.println(min.fun(10,2));
        //PREDICATE
        Predicate<Integer>even=x->x%2==0;
        System.out.println(even.test(9));
        Predicate<String >start=s->s.startsWith("AP");
        System.out.println(start.test("Apple"));

        // Function in java 8
        //it work for you
        Function<Integer,Integer>doublt=x->2*x;
        Function<Integer,Integer>triplt=x->3*x;
        System.out.println(doublt.andThen(triplt).apply(20));
        System.out.println(doublt.apply(20));
        //consumer
        Consumer<Integer>c=x-> System.out.print(x);
        c.accept(23);
        System.out.println();
        List<Integer> l= new ArrayList<>(Arrays.asList(1,2,3));
        Consumer<List<Integer>>consumer=x->{
           for(int i:x)
                System.out.println(i);

        };
        consumer.accept(l);

        // Method reference -->use method without invoking & in place of lemda expression

        List<Integer>ll=new ArrayList(Arrays.asList(1,2,3,6,4,4));
        ll.forEach(x-> System.out.println(x));
       ll.forEach(System.out::println);






    }
}
