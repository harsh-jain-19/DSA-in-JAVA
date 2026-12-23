import java.util.*;
public class contains_duplicate
{
    public static boolean find_contains_duplicate(int[] nums)
    {
        Set<Integer> set = new HashSet<>();
        for(int num : nums)
        {
            if(!set.add(num))
            {
                return true;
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

        boolean x = find_contains_duplicate(arr);
        if(x)
        {
            System.out.println("Array contains Duplicate.");
        }
        else
        {
            System.out.println("Array does not contain duplicate.");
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