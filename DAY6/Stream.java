package BASIC_FOUNDATION.DAY6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
class  Book{
   private String Category;
   private double Price;
   private int PublicationYear;
   private String Title;

    public Book(String category, double price, int publicationYear, String title) {
        Category = category;
        Price = price;
        PublicationYear = publicationYear;
        Title = title;
    }

    public String getCategory() {
        return Category;
    }

    public double getPrice() {
        return Price;
    }

    public int getPublicationYear() {
        return PublicationYear;
    }

    public String getTitle() {
        return Title;
    }
}



public class Stream
{

    public  static void main(String args[])
    {
        List<String> fruits= Arrays.asList("Apple","Banana","Orange","Papaya","Graps","Apple");
        fruits.forEach(System.out::println);
        // Same things you can do by stream
        System.out.println(fruits.stream().collect(Collectors.toList()));
       // System.out.println(fruits.stream().map(x->x.startsWith("A")).toList());

        // How to stream  work lets understands
        List<Integer>numbers=Arrays.asList(1,2,3,4,5,6,7,8,9);
        //List: Even Number from number list
        //List<Integer>even=numbers.stream().filter(x->x%2==0).map(x->x).collect(Collectors.toList());
       // List<Integer>even1=even.stream().map(x->x).collect(Collectors.toList());
      //  System.out.println(even);
        System.out.println(numbers.stream().filter(x->x%2==0).map(x->x).toList());
        // array
        int arr[]={1,3,4,2,7,4,5};
       int ans[]= Arrays.stream(arr).filter(x->x%2==1).map(x->x).toArray();
       for(int v:ans)
           System.out.println(v);
       // Reduces
       // Arrays.stream(arr).reduce((x,y)->x+y).stream().toArray();


            System.out.println(Arrays.stream(arr).reduce((x,y)->x+y).getAsInt());
            //sum of even no squre  in array

        System.out.println(Arrays.stream(arr).filter(n->n%2==0).map(n->n*n).reduce((x,y)->x+y).getAsInt());


        // Searching and find

        System.out.println(Arrays.stream(arr).findFirst().getAsInt());
        System.out.println(Arrays.stream(arr).findAny().getAsInt());
        System.out.println(Arrays.stream(arr).anyMatch(x->x==7));
        System.out.println(Arrays.stream(arr).allMatch(x->x%2==0));

        // Iteration
        //System.out.println(Arrays.stream(arr).iterator().next());
        // classes

        List<Book> library = new ArrayList<>();

        // 2. Create the 10 Book objects
        Book book1 = new Book("Fiction", 15.99, 2022, "The Midnight Library");
        Book book2 = new Book("Science", 25.50, 2018, "Astrophysics for People in a Hurry");
        Book book3 = new Book("Biography", 19.75, 2020, "Becoming");
        Book book4 = new Book("Thriller", 12.00, 2023, "The Silent Patient");
        Book book5 = new Book("Romance", 10.50, 2021, "The Love Hypothesis");
        Book book6 = new Book("History", 30.25, 2015, "Sapiens: A Brief History of Humankind");
        Book book7 = new Book("Fantasy", 18.99, 1997, "Harry Potter and the Sorcerer's Stone");
        Book book8 = new Book("Cooking", 22.00, 2019, "Salt Fat Acid Heat");
        Book book9 = new Book("Self-Help", 14.99, 2013, "Atomic Habits");
        Book book10 = new Book("Travel", 16.50, 2017, "Into the Wild");
        library.add(book1);
        library.add(book2);
        library.add(book3);
        library.add(book4);
        library.add(book5);
        library.add(book6);
        library.add(book7);
        library.add(book8);
        library.add(book9);
        library.add(book10);


        //Filtering Book By price
        System.out.println("---------- Book with Lowest Price -----------------------");

         library.stream().
                 filter(x->0<x.getPrice()&&x.getPrice()<15).collect(Collectors.toList()).
                 forEach(x-> System.out.println("Category:"+x.getCategory()+" Price:"+x.getPrice()+" Publised Year:"+x.getPublicationYear()+" Title:"+x.getTitle()));

// Filtering Book After publised 2015
        System.out.println("-------------Book which publised after 2015-------------------");

        library.stream().
                filter(x->2015<x.getPublicationYear()&&x.getPublicationYear()<2025).toList().
                forEach(x-> System.out.println("Category:"+x.getCategory()+" Price:"+x.getPrice()+" Publised Year:"+x.getPublicationYear()+" Title:"+x.getTitle()));

// sortted Book by price 10 to 15 ,15 to 20 ,20 to 25
        System.out.println("-------------Book with sorted price-------------------");

        library.stream().
                sorted(Comparator.comparingInt(x-> (int) x.getPrice())).toList().
                forEach(x-> System.out.println("Category:"+x.getCategory()+" Price:"+x.getPrice()+" Publised Year:"+x.getPublicationYear()+" Title:"+x.getTitle()));
//total cost of all book
        System.out.println("-------------Total price of all Book-------------------");

        System.out.println( library.stream().map(x->x.getPrice()).reduce((x,y)->x+y));
        

    }

}

