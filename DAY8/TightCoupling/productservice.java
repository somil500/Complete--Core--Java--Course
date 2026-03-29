package BASIC_FOUNDATION.DAY8.TightCoupling;

public class productservice
{
    NotificationService notificationService=new NotificationService();

    public void send(String maessage){
        notificationService.send(maessage);
    }
}
