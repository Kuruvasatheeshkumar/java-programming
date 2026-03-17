import java.util.Scanner;

class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int digits = 0;
        int temp = n;

        // Count digits3
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int sum = 0;
        temp = n;

        // Calculate sum
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);
            temp /= 10;
        }

        // Check Armstrong
        if (sum == original) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}