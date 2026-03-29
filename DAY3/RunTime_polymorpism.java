package BASIC_FOUNDATION.DAY3;
class Father{
    public void Name(){
        System.out.println("Father");
    }
}
class Child extends Father{
    @Override
    public void Name() {
       System.out.println("Child");
    }
}

public class RunTime_polymorpism
{
    public static void main(String args[]){
        //Polymorphism
        Father f1=new Father();
        Father f2=new Child();
        f1.Name();
        f2.Name();
        //Not allowed
       // Child c1=new Father();

        // Inheritence
        Child c1=new Child();
      //  Child c2=new Father();
        c1.Name();

    }

}
