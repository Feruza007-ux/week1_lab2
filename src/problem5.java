import java.util.Scanner;
import static java.lang.Math.sqrt;
public class problem5 {
    public static void main(){
        System.out.print("Enter the length of the sides");
        Scanner input = new Scanner(System.in);
        double length = input.nextInt();
        System.out.print("Enter the height of the sides");
        input = new Scanner(System.in);
        double height = input.nextInt();

        double area = sqrt(3)/4 *length*length;
        double volume = area * height;
        System.out.print ("The area is: " + area);
        System.out.print("The volume is: "+ volume);
    }


}
