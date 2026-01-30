import java.util.Scanner;

public class problem6 {
    public static void main(){
        System.out.print("Enter the price of the meal: ");
        Scanner input = new Scanner(System.in);
        int price = input.nextInt();
        double tax = (price/100)*10;
        double tip = (price/100)*18;
        double total = price + tax + tip;
        System.out.print("Total price: " + total + '\n');
        System.out.print("Tax: " + tax+ '\n');
        System.out.print("Tip: " + tip);
    }
}
