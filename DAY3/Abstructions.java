package BASIC_FOUNDATION.DAY3;
abstract class Bank
{
    String account;
    int Balance;

    public Bank(String account, int bal) {
        this.account = account;
        this.Balance=bal;
    }
    public   abstract   void  deposite(String account, int Balance);
  public abstract void widtrow(String accont,int Balance) ;


}
class seving extends Bank{

    public seving(String account, int bal) {
        super(account, bal);
    }

    @Override
    public void deposite(String acc, int bal) {
       Balance+=bal;
        System.out.println("Amount "+bal+" has successfully deposite in  saving account "+acc);
        System.out.println("Availevel Bal:"+Balance);

    }

    @Override
    public void widtrow(String acc, int bal) {
        Balance-=bal;
        System.out.println("Amount "+bal+"has widtrowol in  current account "+acc);
        System.out.println("Availevel Bal:"+Balance);


    }
}
class current extends  Bank{

    public current(String account, int bal) {
        super(account, bal);
    }

    @Override
    public void deposite(String acc, int bal) {
        Balance+=bal;
        System.out.println("Amount "+bal+" has successfully deposite in account "+acc);
        System.out.println("Availevel Bal:"+Balance);

    }

    @Override
    public void widtrow(String acc, int bal) {
        Balance-=bal;
        System.out.println("Amount "+bal+" has successfully widthrow in account "+acc);
        System.out.println("Availevel Bal:"+Balance);


    }
}
public class Abstructions
{
    public static void main(String[]args){
        seving s=new seving("XXXX38878",200);
        s.widtrow("XXXX38878",120);
        current c=new current("XXXXXX3454",500);
        c.widtrow("XXXXXX3454",100);



    }
}
