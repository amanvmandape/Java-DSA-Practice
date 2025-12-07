package dec_27_25;

import java.util.Random;

public class EvenAndOdd {

    public static void main(String[] args) {
        int[] nums = new int[10];
        Random r = new Random();

        for (int i = 0; i < nums.length; i++)
        {
            nums[i]=r.nextInt(100);
            System.out.print(nums[i]+" ");
        }
        System.out.println();
        int evenCount = 0;
        int oddCount = 0;
        for (int num: nums)
        {
            if(num%2==0)
            {
                evenCount++;
                continue;
            }
            oddCount++;
        }

        System.out.println("There are "+evenCount+" even numbers");
        System.out.println("There are "+oddCount+" odd numbers");
    }

}
