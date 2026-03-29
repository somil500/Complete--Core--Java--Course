package BASIC_FOUNDATION.DAY3;

public class Car_inheritence
{
   private  int speed;
   private String fuel;
   private String Engine;

    public Car_inheritence(int speed,String fuel,String Engne) {
        this.speed = speed;
        this.fuel=fuel;
        this.Engine=Engne;
    }

    public int getSpeed() {
        return speed;
    }

    public String getFuel() {
        return fuel;
    }

    public String getEngine() {
        return Engine;
    }
}
