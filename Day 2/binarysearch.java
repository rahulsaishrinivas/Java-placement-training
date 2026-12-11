import java.util.Arrays;
public class binarysearch{
	public static void main(String[] args){
		int[] a={10,20,30,40,50};
		int index=Arrays.binarySearch(a,30);
		System.out.println(index);
	}
}