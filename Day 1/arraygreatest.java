import java.util.Arrays;
public class arraygreatest{
	public static void main(String[] args){
	int[] nums={10,20,30,40,50};
	int l=nums[0];
	for(int i:nums){
		if(i>l){
			l=i;
			}
		}
	System.out.println(l);
	}
}