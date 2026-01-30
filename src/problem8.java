import java.util.Scanner;

public class problem8 {
    public static void main(){
        System.out.print("Enter the number: ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int first = num%10;
        int second = (num/10)%10;
        int third = (num/100)%10;
        int fourth = (num/1000)%10;
        int total = first + second + third + fourth;
        System.out.print(total);
    }
}
