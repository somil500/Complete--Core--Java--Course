package BASIC_FOUNDATION.DAY8.TightCoupling;

public class Userservice
{
    NotificationService notificationService= new NotificationService();

    public  void notifyuser(String message){
        notificationService.send(message);
       // System.out.println(message);
    }

}
