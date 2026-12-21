import java.util.*;
public class majority_element
{
    public static int find_majorityElement(int[] nums)
    {
        int count = 0;
        int candidate = 0;
        int n = nums.length;
        for(int i = 0; i < n; i++)
        {
            if(count == 0)
            {
                candidate = nums[i];
            }
            if(candidate == nums[i])
            {
                count++;
            }
            else
            {
                count--;
            }
        }
        return candidate;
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

        int x = find_majorityElement(arr);
        System.out.println("Majority Element In Your Array = "+x);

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