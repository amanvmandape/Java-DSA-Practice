package dec_27_25;

import java.util.Random;

public class LinearSearch {

    public static void main(String[] args) {

        int[] nums = new int[10];
        Random r = new Random();

        for(int i=0; i<10; i++)
        {
            nums[i] = r.nextInt(100);
            System.out.print(nums[i]+" ");
        }
        System.out.println();

        int searchNum = 13;
        boolean isPresent = false;
        for (int num: nums)
        {
            if(num==searchNum)
            {
                isPresent = true;
                break;
            }
        }

        String state = isPresent ? "present" : "not present";

        System.out.println("Number "+searchNum+" is "+state);
    }
}
