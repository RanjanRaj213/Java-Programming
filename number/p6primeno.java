import java.util.Scanner;

public class p6primeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a starting number");
        int st = sc.nextInt();
        System.out.println("Enter a ending number");
        int end = sc.nextInt();

        int count = 0;

        for (int i = end; i >= st; i--) {

            int n = i;
            boolean flag = true;

            if (n <= 1) {
                flag = false;
            }

            for (int j = 2; j <= n / 2; j++) {
                if (n % j == 0) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                count++;

                if (count == 2) {
                    System.out.println(n);
                    break;
                }
            }
        }

        sc.close();
    }
}