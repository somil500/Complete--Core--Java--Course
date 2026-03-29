package BASIC_FOUNDATION.DAY6;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

@FunctionalInterface
 interface   BookAction{
     abstract  void perform();
    // abstract void task();
   default  void make(){
       System.out.println("this is make ");

    }
    public static void run(){
        System.out.println("this is static run");

    }




}
// Lemda expression
//()->{}

public class Functional_programming
{
    public static void main(String args[])
    {
        BookAction action =()->
       {
                System.out.println("perform");
            };



        //action.task();
        action.perform();
       action.make();
        BookAction.run();
        // Thread interface
        new  Thread(()->System.out.println("new thread is created ")).run();
        //function interface
        Function f=x-> {
            System.out.println(" "+x);
            return x;
        };
        f.apply(2);
        Function<Integer,Integer> f2=(x)->x*2 ;
        Function<Integer,Integer>add=(a)-> a+3;
        Function<Integer,Integer>sub=(a)->a*2;
        Function<Integer, Integer>combine=add.andThen(sub);
       combine.apply(10);
        System.out.println(combine.apply(10));
       // Method Reference
        //::
        List<String>names= Arrays.asList("Alice","Charlie","Bob");

        //System.out.println(String);
        //names.addAll(Arrays.asList("Riya","aniket"));
       // names.addAll(3,new ArrayList<>(Arrays.asList("Riya")));
        //it uses a consumer consume  one perameter but no return any value
        //names.foreach(x->Sysrem.out.println(x));
          names.forEach(System.out::println);

          // bifunction
        BiFunction biFunction=(x,y)->x.equals(y);
        System.out.println( biFunction.apply(10,20));
        BiFunction<Integer,Integer,Integer> biFunction1=Integer::sum;
        System.out.println(biFunction1.apply(10,20));

        //consumer
        List<Integer>ll=Arrays.asList(1,2,3,4);

        Consumer<Integer> consumer=x-> System.out.println(x*3);
        ll.forEach(x->consumer.accept(x));
       // consumer.accept("hello");
        //bi --consumer
        BiConsumer biConsumer=(x,y)-> System.out.println(x.toString()+y.toString());
        biConsumer.accept("somil","dhakad");

        //predicate
        Predicate<Integer> predicate=(x)->x%2==0;
        predicate.test(30);
        System.out.println(predicate.test(10));
;
        System.out.println(predicate.test(11));
        //bipredicate
        BiPredicate biPredicate=(x,y)->x==y;
        biPredicate.test("hello","hello");
        System.out.println( biPredicate.test("hello","hellow"));



    }

}
