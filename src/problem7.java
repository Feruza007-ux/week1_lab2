import java.util.Scanner;

public class problem7 {
    public static void main(){
        System.out.print("Enter the driving distance: ");
        Scanner input = new Scanner(System.in);
        double distance = input.nextDouble();
        System.out.print("Enter miles per gallon: ");
        input = new Scanner(System.in);
        double miles = input.nextDouble();
        System.out.print("Enter the price per gallon: ");
        input = new Scanner(System.in);
        double price = input.nextDouble();
        double cost =  (distance / miles)*price;
        System.out.print("The cost of driving is: "+ cost + "$");


    }
}
