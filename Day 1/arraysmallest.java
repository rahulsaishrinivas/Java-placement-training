import java.util.Arrays;
public class arraysmallest{
	public static void main(String[] args){
	int[] nums={10,20,30,40,50};
	int m=nums[0];
	for(int i:nums){
		if(i<m){
			m=i;
			}
		}
	System.out.println(m);
	}
}