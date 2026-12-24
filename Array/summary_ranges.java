import java.util.*;
public class summary_ranges
{
    public static List<String> find_summary_ranges(int[] nums)
    {
        List<String> ans = new ArrayList<>();

        int n = nums.length;
        if (n == 0) {
            return ans;
        }

        int start = nums[0];

        for (int i = 1; i < n; i++) {

            if ((long) nums[i] != (long) nums[i - 1] + 1) {

                if (start == nums[i - 1]) {
                    ans.add(String.valueOf(start));
                } else {
                    ans.add(start + "->" + nums[i - 1]);
                }

                start = nums[i];
            }
        }

        // Handle the last range
        if (start == nums[n - 1]) {
            ans.add(String.valueOf(start));
        } else {
            ans.add(start + "->" + nums[n - 1]);
        }

        return ans;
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

        List<String> ans = find_summary_ranges(arr);
        System.out.println("Summary Ranges = "+ans);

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