import java.util.Arrays;
public class arrayfill{
	public static void main(String[] args){
		int[] a={10,20,30,40,50};
		Arrays.fill(a,1,4,0);
		System.out.println(Arrays.toString(a));
	}
}