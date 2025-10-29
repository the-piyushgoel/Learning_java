import java.util.Scanner;

class Number{
    public static boolean isZero(double n){
        if(n==0) return true;
        else return false;
    }

    public static boolean  isPrime(double n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }

    public static boolean isPositive(double n){
        if(n<0) return false;
        return true;
    }

    public static boolean isEven(double n){
        if(n%2==0) return false;
        return true;
    }

    public static boolean isArmstrong(double n){
        double x = n,flag = n;
        double cnt = 0;
        while(x>0){
            cnt++;
            x/=10;
        }
        while(flag>0){
            int z=1;
            for(int i=0;i<cnt;i++){
                z*=flag%10;
            }
            x+=z;
            flag/=10;
        }
        return n == x;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        double x = sc.nextDouble();

        boolean res = isZero(x);
        System.out.print("Is Zero:");
        System.out.println(res);

        res = isPrime(x);
        System.out.print("Is Prime:");
        System.out.println(res);

        res = isPositive(x);
        System.out.print("Is Positive:");
        System.out.println(res);

        System.out.print("Is Negative:");
        System.out.println(!res);

        res = isEven(x);
        System.out.print("Is Even:");
        System.out.println(res);

        System.out.print("Is odd:");
        System.out.println(!res);
        
        res = isArmstrong(x);
        System.out.print("Is Armstrong:");
        System.out.println(res);
    }
}