import java.util.*;
public class intersection_optimal
{
    public static int[] find_intersection(int[] nums1, int[] nums2)
    {
        int[] ans = new int[Math.min(nums1.length, nums2.length)];
        int cnt = 0;
        boolean[] flag = new boolean[1001];
        for(int num: nums1)
        {
            flag[num] = true;
        }
        for(int num: nums2)
        {
            if(flag[num])
            {
                ans[cnt++] = num;
                flag[num] = false;
            }
        }
        return Arrays.copyOf(ans, cnt);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size Of Your Array1.");
        int n1 = sc.nextInt();
        int [] arr1 = new int[n1];
        System.out.println("Enter the elements of your Array.");
        for(int i = 0; i < n1; i++)
        {
            System.out.println("Enter the "+i+" element");
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the Size Of Your Array2.");
        int n2 = sc.nextInt();
        int [] arr2 = new int[n2];
        System.out.println("Enter the elements of your Array.");
        for(int i = 0; i < n2; i++)
        {
            System.out.println("Enter the "+i+" element");
            arr2[i] = sc.nextInt();
        }
        

        int[] ans = find_intersection(arr1, arr2);

        System.out.println("Arrays you have entered.");
        for(int i = 0; i < n1; i++)
        {
            if(i == 0)
            {
                System.out.print(arr1[i]);
            }
            else
            {
                System.out.print(", "+arr1[i]);
            }
        }
        for(int i = 0; i < n2; i++)
        {
            if(i == 0)
            {
                System.out.print("\n"+arr2[i]);
            }
            else
            {
                System.out.print(", "+arr2[i]);
            }
        }
        System.out.println("\nArrays after intersection.");
        for(int i = 0; i < ans.length; i++)
        {
            if(i == 0)
            {
                System.out.print(ans[i]);
            }
            else
            {
                System.out.print(", "+ans[i]);
            }
        }
    }
}