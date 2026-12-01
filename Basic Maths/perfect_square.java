import java.util.Scanner;
public class perfect_square
{
    public static boolean find_isPerfectSquare(int n)
    {
        int low = 1;
        int high = n;
        while(low <= high)
        {
            int mid = (low + high) / 2;
            int square = mid * mid;
            if(square == n)
            {
                return true;
            }
            else if(square > n)
            {
                high = mid - 1;
            }
            else
            {
                low = mid + 1;
            }
        }
        return false;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to know is a perfect square or not.");
        int n = sc.nextInt();
        boolean isPerfectSquare = find_isPerfectSquare(n);
        if(isPerfectSquare)
        {
            System.out.println(n+" is a Perfect Square.");
        }
        else
        {
            System.out.println(n+" is not a Perfect Square.");
        }
    }
}