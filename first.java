import java.util.Scanner;;
public class first {
    int price;
    String author;
    String title;
    first(int price,String author,String title){
        this.price = price;
        this.author = author;
        this.title = title;
    }
first(){
    System.out.println("hello");
}
    public void displayDetails(){
        System.out.print("Book details are: "+" "+ price + " "+author+" " + title);

    }
      public static void main(String[] args){
            Scanner sc= new Scanner(System.in);

        first[] book = new first[10]; // array of object
        for(int i=0;i<10;i++){
         System.out.println(i+" ");
         int  price = sc.nextInt();
         String author = sc.next();
         String  title = sc.next();
         book[i] = new first(price,author,title);
         book[i].displayDetails();


        }
        
    }
}
// Create a class Book with the following:

// Attributes: title, author, price.

// A constructor to initialize these values.

// A method displayDetails() that prints book details.

// Create 2 objects of this class in main and call the method for each.