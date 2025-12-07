package dec_27_25;

import java.util.Random;

class LargestNum
{
	public static void main(String args[])
	{
		int[] nums = new int[10];
		Random r = new Random();

		for(int i=0; i<10; i++)
		{
			nums[i] = r.nextInt(100);
			System.out.print(nums[i]+" ");
		}
		
		int largest = nums[0];
		for(int i=1; i<10; i++)
		{
			if(nums[i]>largest)
			{
				largest = nums[i];
			}
		}
		System.out.println("Largest number is: "+largest);
	}
}