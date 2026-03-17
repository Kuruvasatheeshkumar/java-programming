import java.util.Scanner;
import java.util.Arrays;

class SortArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }
}