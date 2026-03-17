import java.util.Scanner;

class MinMaxArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int first = sc.nextInt();
        int min = first;
        int max = first;

        for (int i = 1; i < N; i++) {
            int num = sc.nextInt();

            if (num < min) {
                min = num;
            }

            if (num > max) {
                max = num;
            }
        }

        System.out.println(min + " " + max);
    }
}