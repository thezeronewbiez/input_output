import com.npru.se.SubMain;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        IO.print("Input yourname : ");
        String name = input.nextLine();

        IO.print("Input your Age : ");
        byte age = input.nextByte();

        IO.println("Your name is : " + name);
        IO.println("Your age is : " + age);

        if(age >= 18){
            IO.println(name.toUpperCase()+" You can Vote for Canidate");
            }else{
            IO.println(name.toUpperCase()+" You can't Vote for Canidate");
        }
        // int amountOfStudent = 20;
        // double price = 20.50;
        // String productName = "Mocha Coffee";

        // System.out.printf("Number of Student : %d %n" ,amountOfStudent);
        // System.out.printf("Price is : %.2f \n",price);
        // System.out.printf("%s : %.2f \n",productName,price);
        // System.out.printf("%s : %.2f \n","Late Coffee",42.25);
        // System.out.println("Hello Main");
        // SubMain sub = new SubMain();
        // sub.HelloSubMain();
    }
}


