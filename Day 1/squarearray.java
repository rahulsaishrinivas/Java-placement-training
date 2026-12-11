import java.util.Arrays;
public class squarearray{
	public static void main(String[] args){
		int[] nums={2,5,3,8,6,9};
		for(int i=0;i<nums.length;i++){
			nums[i]=nums[i]*nums[i];
		}
		for(int i:nums){
			System.out.print(i+" ");
		}
	}
}