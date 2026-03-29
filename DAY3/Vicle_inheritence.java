package BASIC_FOUNDATION.DAY3;

public class Vicle_inheritence extends Car_inheritence
{
    private boolean Break;
    private  String door;
    Vicle_inheritence(int speed, boolean Break, String door, String fuiel ,String engine){
        super(speed,fuiel,engine);
        this.Break=Break;
        this.door=door;
    }

    public boolean isBreak() {
        return Break;
    }

    public String getDoor() {
        return door;
    }
}
