package BASIC_FOUNDATION.DAY8.TightCoupling;

public class AppMain
{
    public static void main(String args[]){
        Userservice u=new Userservice();
        productservice p= new productservice();
        u.notifyuser("user ");
        p.send("Product ");

    }

}
