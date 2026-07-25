import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {

            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int suma = a;

            for (int j = 0; j < n; j++) {

                suma += (1 << j) * b;
                System.out.print(suma);

                if (j < n - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        in.close();
    }
}