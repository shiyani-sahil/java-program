/*Create class “Friend” which have following properties:
Data Members: name, address, mobile-no and email-id.
Method: display.
Write a program which will insert details of Friend through
no argument constructor and display information of it
through display method.*/
import java.util.Scanner;
class Friend{
    String name,address,email_Id;
    int number;

     Friend() {
        Scanner n=new Scanner(System.in);
        System.out.println("enter the name");
        name=n.nextLine();
        System.out.println("enter the address");
        address=n.nextLine();
        System.out.println("enter the email id ");
        email_Id=n.nextLine();
        System.out.println("enter the mobile number");
        number=n.nextInt();
        
    }
    void Display()
    {
        System.out.println("profile");
        System.out.println("name     : "+name);
        System.out.println("address  : "+address);
        System.out.println("email id : "+email_Id);
        System.out.println("number   : "+number);
    }
    
}

public class p6 {
    public static void main(String arge[])
    {
        Friend f1=new Friend();
        f1.Display();
    }
}
