import java.util.Scanner;
public class problem9 {
    public static void main(){
        System.out.print("Enter the num 1: ");
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        System.out.print("Enter the num 2: ");
        input = new Scanner(System.in);
        int b = input.nextInt();
        System.out.print("Enter the num 3: ");
        input = new Scanner(System.in);
        int c = input.nextInt();

        int min = Math.min(a, Math.min(b,c));
        int max = Math.max(a, Math.max(b,c));
        int middle = a + b + c - max - min;
        System.out.print(min + " "+ middle + " "+ max);


    }
}
