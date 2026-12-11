import java.util.Arrays;
public class arraycompare{
	public static void main(String[] args){
		int[] a={10,20};
		int[] b={5,20};
		int[] c={10,20};
		System.out.println(Arrays.compare(a,b));
		System.out.println(Arrays.compare(b,c));
		System.out.println(Arrays.compare(a,c));
		System.out.println(Arrays.mismatch(a,b));
		System.out.println(Arrays.mismatch(a,c));
	}
}