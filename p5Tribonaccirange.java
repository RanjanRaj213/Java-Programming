import java.util.Scanner;

public class p5Tribonaccirange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter range:");
        int range = sc.nextInt();

        int a = 0;
        int b = 1;
        int c = 1;

        while (a <= range) {

            System.out.print(a + " ");

            int d = a + b + c;

            a = b;
            b = c;
            c = d;
        }

        sc.close();
    }
}