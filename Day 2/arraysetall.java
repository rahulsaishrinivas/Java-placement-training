import java.util.Arrays;
public class arraysetall{
	public static void main(String[] args){
		int[] a=new int[5];
		Arrays.setAll(a, i->(i+1)*10);
		System.out.println(Arrays.toString(a));
	}
}