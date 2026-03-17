import java.util.Scanner;

class Primenumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int num = 2; num <= N; num++) 
        {
            boolean isPrime = true;

            // Check if num is prime
            for (int i = 2; i * i <= num; i++) 
            {
                if (num % i == 0) 
                {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) 
            {
                System.out.print(num + " ");
            }
        }
    }
}