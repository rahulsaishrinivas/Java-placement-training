import java.util.Arrays;
public class copyofarray{
	public static void main(String[] args){
		int[] a= {10,20,30,40,50};
		int[] b= Arrays.copyOfRange(a,0,4);
		System.out.println(Arrays.toString(b));
	}
}