package dec_27_25;

import java.util.Random;

public class SumOfArray {

    public static void main(String[] args) {
        int[] nums = new int[10];
        Random r = new Random();

        for(int i = 0; i < nums.length; i++)
        {
            nums[i]=r.nextInt(100);
            System.out.print(nums[i]+" ");
        }

        int sum = 0;
        for(int num: nums)
        {
           sum+=num;
        }
        System.out.println("The sum of array is: "+sum);
    }
}
