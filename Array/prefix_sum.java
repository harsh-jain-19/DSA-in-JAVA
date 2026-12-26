// LEETCODE: RANGE SUM QUERY - IMMUTEABLE
import java.util.*;
public class prefix_sum
{
    public static int find_prefix_sum(int[] prefix, int left, int right)
    {
        if(left == 0)
        {
            return prefix[right];
        }
        return prefix[right] - prefix[left-1];
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size Of Your Array.");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements of your Array.");
        for(int i = 0; i < n; i++)
        {
            System.out.println("Enter the "+i+" element");
            arr[i] = sc.nextInt();
        }

        int [] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i = 1; i < n; i++)
        {
            prefix[i] = prefix[i-1] + arr[i];
        }
        System.out.println("Enter from which index you want Sum.");
        int left = sc.nextInt();
        System.out.println("Enter till which index you want Sum.");
        int right = sc.nextInt();

        int ans = find_prefix_sum(prefix,left,right);
        System.out.println("Sum from index "+left+" to index "+right+" = "+ans);

        System.out.println("Array you have entered.");
        for(int i = 0; i < n; i++)
        {
            if(i == 0)
            {
                System.out.print(arr[i]);
            }
            else
            {
                System.out.print(", "+arr[i]);
            }
        }
    }
}