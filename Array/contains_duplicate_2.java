import java.util.*;
public class contains_duplicate_2
{
    public static boolean find_contains_duplicate(int[] nums, int k)
    {
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++)
        {
            if(!set.add(nums[i]))
            {
                for(int j = 0; j < i; j++)
                {
                    if(nums[j] == nums[i])
                    {
                        if((i-j) <= k)
                        {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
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

        // Diffrence between the indexes of same value should be less than equal to k.
        System.out.println("Enter the value k.");
        int k = sc.nextInt();

        boolean x = find_contains_duplicate(arr,k);
        if(x)
        {
            System.out.println("Array contains Duplicate whose indexes diffrence <= "+k);
        }
        else
        {
            System.out.println("Array does not contains Duplicate whose indexes diffrence <= "+k);
        }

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