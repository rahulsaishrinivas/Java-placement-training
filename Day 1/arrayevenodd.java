import java.util.Arrays;
public class arrayevenodd{
	public static void main(String[] args){
	int[] nums={11,20,31,40,51};
	int e=0;
	int o=0;
	for(int i:nums){
		if(i%2==0){
			e++;
		}else{
			o++;
		}
	}
	System.out.println("Even: "+e);
	System.out.println("Odd: "+o);
	}
}