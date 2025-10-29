
import java.util.Scanner;

class LargestAmong3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value for Int1: ");
        int x = sc.nextInt();
        System.out.println("\nEnter value for Int2: ");
        int y = sc.nextInt();
        System.out.println("\nEnter value for Int3: ");
        int z = sc.nextInt();
        System.out.println("\nThe Value of largest among them is: ");
        if (x >= y && x >= z) {
            System.out.println(x);
        } else if (y >= z && y >= x) {
            System.out.println(y);
        } else {
            System.out.println(z);
        }
    }
}
