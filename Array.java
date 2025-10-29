
import java.util.Scanner;

class Array {

    public static void main(String args[]) {
        int[] array = new int[100];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of element in array: ");
        int n = sc.nextInt();
        int maxi = 0;
        int mini = 0;
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
            if (i == 0) {
                maxi = array[i];
                mini = array[i];
            } else {
                if (mini < array[i]) {
                    mini = array[i];
                }
                if (maxi > array[i]) {
                    maxi = array[i];
                }
            }
        }
        System.out.println("The largest and the smallest values among the array are: ");
        System.out.println(maxi);
        System.out.println(mini);
    }
}
