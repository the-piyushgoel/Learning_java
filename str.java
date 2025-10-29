
import java.util.Scanner;

class str {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();
        int n = s.length();

        int palin = 1;
        for (int i = 0; i < n / 2; i++) {
            if (s.charAt(i) != s.charAt(n - i - 1)) {
                palin = 0;
                break;
            }
        }
        System.out.print("Reverse string is: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(s.charAt(i));
        }
        System.out.println("");
        System.out.println("No. of characters: " + s.length());

        if (palin == 1) {
            System.out.println("It is palindrome!"); 
        }else {
            System.out.println("It is not palindrome!");
        }
    }
}
