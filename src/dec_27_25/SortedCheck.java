package dec_27_25;

public class SortedCheck {
    public static void main(String[] args) {
        int[] nums = {1,2,34,4,5,6,7,8};
        boolean isSorted = true;

        int previous = nums[0];
        for(int num: nums)
        {
            if(previous>num)
            {
                isSorted = false;
                break;
            }
            previous = num;
        }
        String state = (isSorted)?"Sorted":"Unsorted";

        System.out.println("Array is "+state);
    }
}
