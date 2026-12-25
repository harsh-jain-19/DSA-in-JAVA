import java.util.*;
public class missing_number
{
    public static int find_missing_number(int[] nums)
    {
        int n = nums.length;
        boolean []flag = new boolean[n+1];
        for(int i = 0; i < n; i++)
        {
            flag[nums[i]] = true;
        }
        for(int i = 0; i < n+1; i++)
        {
            if(flag[i] == false)
            {
                return i;
            }
        }

        return 0;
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

        int ans = find_missing_number(arr);
        System.out.println("Missing Number = "+ans);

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