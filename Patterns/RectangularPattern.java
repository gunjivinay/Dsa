package Patterns;

import java.util.Scanner;

public class RectangularPattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the Number of Rows :");
        int n = input.nextInt();

        System.out.print("Enter the Number of Columns :");
        int m = input.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
