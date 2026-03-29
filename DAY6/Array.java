package BASIC_FOUNDATION.DAY6;

import java.util.Arrays;

public class Array
{
    public  static  void main(String args[]){
        int arr1[]={2,6,3,6,9,8,2,7,10};
        int arr2[]={4,12,6,12,1,10
                ,4,14,20};

       // int smallest=Integer.MAX_VALUE;
        for(int i=0;i<arr1.length;i++){
            int smallest= arr1[i];
            int index=i;
            for(int j=i;j<arr1.length;j++){
                if(arr1[j]<smallest){
                    smallest=arr1[j];
                    index=j;
                }

            }
            //for arr1
            int temp=arr1[i];
            arr1[i]=arr1[index];
            arr1[index]=temp;
            // for arr2
            int temp1=arr2[i];
            arr2[i]=arr2[index];
            arr2[index]=temp1;


        }
        for (int v:arr1)
            System.out.println(v);
        for (int v:arr2)
            System.out.println(v);


    }

}
