import java.util.Arrays;
public class arraysort{
	public static void main(String[] args){
		int[] a= {40,10,30,20};
		Arrays.sort(a,1,4);
		System.out.println(Arrays.toString(a));
	}
}