import java.util.Scanner;
public class happy_numbers
{
    public static boolean find_isHappy(int n)
    {
        int slow = n;
        int fast = n;
        do
        {
            slow = getSum(slow);
            fast = getSum(getSum(fast));
        }while(slow != fast);
        return slow == 1;
    }
    public static int getSum(int x)
    {
        int lastdigit;
        int sum = 0;
        while(x > 0)
        {
            lastdigit = x % 10;
            sum += lastdigit * lastdigit;
            x = x / 10;
        }
        return sum;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to find is Happy Or Not");
        int n = sc.nextInt();
        boolean isHappy = find_isHappy(n);
        if(isHappy)
        {
            System.out.println(n+" is a Happy Number.");
        }
        else
        {
            System.out.println(n+" is not a Happy Number.");
        }
    }
}