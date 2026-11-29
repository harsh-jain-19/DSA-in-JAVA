import java.util.*;
public class largest_digit_in_a_number
{
    public static int largestDigit(int n)
    {
        int largest = 0;
        int lastdigit;
        while(n != 0)
        {
            lastdigit = n % 10;
            n = n / 10;
            if(largest < lastdigit)
            {
                largest = lastdigit;
            }
        }
        return largest;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number whose largest digit you want to find.");
        int n = sc.nextInt();
        int x = largestDigit(n);
        System.out.println("Largest digit in "+n+" = "+x);
    }
}