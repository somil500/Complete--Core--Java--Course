package BASIC_FOUNDATION.DAY5;

import java.util.Scanner;

class  student_Rigistrataion_form{
    private String Email;
    private String Name;
    private int Age;
    private int Roll_n0;
    private long Adhar_no;
    private long Contact;
    private int percentage;

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        if(email.endsWith("@gmail.com"))
        Email = email;
        else
            throw new RuntimeException("This is not Valid Email");
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        if(name.contains(" "))
        Name = name;
        else
            throw new RuntimeException("This is not valid full  name ");
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        if(18<age&&age<36)
        Age = age;
        else
            throw new RuntimeException("You are not Eligble ");

    }

    public int getRoll_n0() {

        return Roll_n0;
    }

    public void setRoll_n0(int roll_n0) {
        if(100<roll_n0&&roll_n0<1000)
        Roll_n0 = roll_n0;
        else
            throw new RuntimeException("This is not valid roll no ");
    }

    public long getAdhar_no() {
        return Adhar_no;
    }

    public void setAdhar_no(long adhar_no) {
        String str=Long.toString(adhar_no);
        if(str.length()==12)
        Adhar_no = adhar_no;
        else
            throw new RuntimeException("This is not valid Adhar no ");
    }

    public long getContact() {
        return Contact;
    }

    public void setContact(long contact) {
        String str=Long.toString(contact);
        if(str.length()==10)
        Contact = contact;
        else
           throw new RuntimeException("This invalid number");
    }

    public int getPercentage() {
        return percentage;
    }

    public void setPercentage(int percentage) {
        if(60<=percentage&&percentage<101)
        this.percentage = percentage;
        else
            throw new RuntimeException("You are not eligble");
    }
}

public class Throw_throws
{
    public static void main(String args[]){
        student_Rigistrataion_form s=new
                student_Rigistrataion_form();
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println(" Enter Email Id");
            String email=sc.nextLine();
            System.out.println("Enter Full Name ");
            String Name=sc.nextLine();
            System.out.println("Enter Age");
            int age=sc.nextInt();
            System.out.println("Enter Roll Number");
            int Roll_n0=sc.nextInt();
            System.out.println("Enter Adhar Number");
            long Adhar_no=sc.nextLong();
            System.out.println("Enter Contact Number");
            long Contact=sc.nextLong();
            System.out.println("Enter Class X percentage");
            int percentage=sc.nextInt();
            s.setEmail(email);
            s.setName(Name);
            s.setAge(age);
            s.setRoll_n0(Roll_n0);
            s.setContact(Contact);
            s.setAdhar_no(Adhar_no);
            s.setPercentage(percentage);
            System.out.println("Your Information Has successfully Sumbitted");
     


        }catch (Exception e){
            System.out.println("Please Enter the correct value "+e);
        }



    }
}
