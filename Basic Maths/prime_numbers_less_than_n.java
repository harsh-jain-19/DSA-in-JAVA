import java.util.*;
public class prime_numbers_less_than_n
{
    public static int find_primeNumbers(int n)
    {
        boolean [] isPrime = new boolean[n];
        if(n <= 2)
        {
            return 0;
        }
        Arrays.fill(isPrime,true);
        isPrime[0] = false;
        isPrime[1] = false;

        for(int i = 2; i*i < n; i++)
        {
            if(isPrime[i])
            {
                for(int j =i*i; j < n; j += i)
                {
                    isPrime[j] = false;
                }
            }
            
        }
        int count = 0;
        for(int i = 2; i < n; i++)
        {
            if(isPrime[i])
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number before which you want to count all prime numbers.");
        int n = sc.nextInt();
        int x = find_primeNumbers(n);
        System.out.println("Their are "+x+" Prime Numbers Less than "+n);
    }
}