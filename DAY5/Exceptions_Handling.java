package BASIC_FOUNDATION.DAY5;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Exceptions_Handling
{
    public static void main(String args[]) throws FileNotFoundException {
int arr[]={1,2,3};


        try{ //uncheaked expection
            //Expection generating statement
            int a=10;
           int c= arr[4];
            int b=10/0;
           // System.out.printf("done");
          // int c= arr[-1];

        }
        catch(IndexOutOfBoundsException e){
            //Expection Handling Statement
            System.out.println(e);
            //System.out.println(20+23);

        }catch (ArithmeticException e){
            System.out.println(e);
        }

        try{
            System.out.println(arr[8]);
        }catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.printf("radhe radhe");
        }
        System.out.printf("done");
        // cheaked  expection it must be handle Filenotexpection
        try {
            FileReader fileReader = new FileReader("Expections_Handling.java");
        }catch (IOException e){
            System.out.println(e);
        }
    }
}
