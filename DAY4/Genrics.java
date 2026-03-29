package BASIC_FOUNDATION.DAY4;

import java.util.ArrayList;
import java.util.List;

class People{
   private int Id;
   private int age;
   private String Name;
   private String Role;
   private boolean Active;

    public People(int id,int age,String name,String role,boolean active) {
        this.age = age;
        this.Name =name;
        this.Id=id;
        this.Role=role;
        this.Active=active;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public int getAge() {
        return age;
    }

    public String getRole() {
        return Role;
    }

    public boolean isActive() {
        return Active;
    }
}

public class Genrics {


    public static void  main(String arg[]) {
        List<People> user = new ArrayList<>();
        user.add(new People(1,18, "Ram","Forming",true));
        user.add(new People(2,17, "Rani","Student",false));
        user.add(new People(3,20, "Raja","Forming",true));
        user.add(new People(4,19, "amil","student",true));
        user.add(new People(5,18, "Ramdyal","Manager",false));
        user.add(new People(6,18, "manu","Forming",true));
        user.add(new People(7,17, "satyam","Student",false));
        user.add(new People(8,20, "yuvraj","Forming",true));
        user.add(new People(9,19, "radha","student",true));
        user.add(new People(10,18, "krishana","Manager",false));

        for(People p:user){
            System.out.println("Name: "+p.getName());

            System.out.println("ID: "+p.getId());
            System.out.println("Age: "+p.getAge());

            System.out.println("Role: "+p.getRole());
            System.out.println("Active: "+p.isActive());
            System.out.println("---------User-----------");
        }

    }


}
