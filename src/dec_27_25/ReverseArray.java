package dec_27_25;

import java.util.Random;

public class ReverseArray {
    public static void main(String[] args) {
        int[] nums = new int[10];
        Random r = new Random();

        for(int i=0; i<10; i++)
        {
            nums[i] = r.nextInt(100);
            System.out.print(nums[i]+" ");
        }
        System.out.println();

        for(int i=0; i< nums.length/2; i++)
        {
            int temp = nums[i];
            nums[i] = nums[nums.length-i-1];
            nums[nums.length-i-1] = temp;

        }

        for (int num: nums)
        {
            System.out.print(num+" ");
        }
    }
}
