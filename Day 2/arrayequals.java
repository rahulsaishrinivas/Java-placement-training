import java.util.Arrays;
public class arrayequals{
	public static void main(String[] args){
		int[] a={1,2,3};
		int[] b={1,2,3};
		System.out.println(Arrays.equals(a,b));
		int[][] c={{1,2},{3,4}};
		int[][] d={{1,2},{3,4}};
		System.out.println(Arrays.deepEquals(c,d));
	}
}