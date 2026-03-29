package BASIC_FOUNDATION.DAY4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class person{
    int age;
    String Name;

    public person(int age ,String name) {
        this.age = age;
        this.Name=name;
    }


}


public class Listdemo {
    public static void main(String args[]){
        List user=new ArrayList<>();
        user.add(2);
        user.add("A");
        user.add("Radha");
        user.add('K');
        user.add(true);
        System.out.printf
                (user.toString());
        user.add(2, "Krishna");
        System.out.printf(user.toString());
        person p1=new person(20,"amil");
        person p2=new person(30,"rahul");
        Set s=new HashSet();
        s.add(p1);
        s.add(p2);



    }
}
