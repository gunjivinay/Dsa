import java.util.Scanner;

public class Factorial {


    static int fact(int n){
        int result = 1;
        for(int i = 1; i <= n; i++){
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Number to Check the Factorial :");
        int n = input.nextInt();
        int res = fact(n);
        System.out.println("The Factorial of " + n + " is " + res);

        input.close();
    }
}
