package BASIC_FOUNDATION.DAY3;

public class Class_obj {
    public static void main(String args[]) {
        // Topic 1 class and object
        Car car1 = new Car();
        car1.brand = "BMW";
        car1.speed = 50;
        car1.colure = "Yellow";
        car1.driver();
        Car car2 = new Car();
        car2.brand = "Suzuki";
        car2.speed = 45;
        car2.colure = "Yellow";
        car2.driver();
        // Topic 2 class constructor
        Construtor con = new Construtor(100, "Handphone", "Redex");
        //Topic 3 Record Based on constructor and getter
        Bike b= new Bike("TVS", 20);
        System.out.println("Brand is "+b.brand());
        System.out.println("Speed is "+b.speed());
        // Encapsulation In object oriented programing
        Encapsulation cap= new Encapsulation();
        cap.setId(1);
        cap.setRollno("0126IT22114");
        cap.setBranch("IT");
        cap.setResult(true);
        System.out.println("ID-->"+cap.aceess_id(cap));
        System.out.println("rollno-->"+cap.getRollno());
        System.out.println("Branch-->"+cap.getBranch());
        System.out.println("Result-->"+cap.isResult());
        // Tpic 4 Inheritence
        Vicle_inheritence v=new Vicle_inheritence(20,true,"open","desile","Four Strok");
        System.out.println("speed-->"+v.getSpeed());
        System.out.println("Break-->"+v.isBreak());
        System.out.println("door-->"+v.getDoor());
        System.out.println("fuil-->"+v.getFuel());
        System.out.println("engine-->"+v.getEngine());





    }
}
