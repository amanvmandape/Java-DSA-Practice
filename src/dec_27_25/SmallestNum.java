package dec_27_25;

import java.util.Random;

class SmallestNum
{
	public static void main(String[] args)
	{
		int[] nums = new int[10];
		Random r = new Random();

		for(int i=0; i<10; i++)
		{
			nums[i] = r.nextInt(100);
			System.out.print(nums[i]+" ");
		}

		int smallest = nums[0];

		for(int i=1; i<nums.length; i++)
		{
			if(nums[i]<smallest)
			{
				smallest = nums[i];
			}
		}

		System.out.println("Smallest number is "+smallest);

	}
}