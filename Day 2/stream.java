import java.util.Arrays;
public class stream{
	public static void main(String[] args){
		/*int[] a={10,20,30,40,50};
		int sum=Arrays.stream(a).sum();
		System.out.println(sum);

		int min=Arrays.stream(a).min().orElse(0);
		System.out.println(min);

		double avg=Arrays.stream(a).average().orElse(0);
		System.out.println(avg);

		int[] a={1,2,3,4,5,6};
		int[] even=Arrays.stream(a).filter(x->x%2==0).toArray();
		System.out.println(Arrays.toString(even));*/

		int[] a={1,2,3,4,5,6};
		long count=Arrays.stream(a).filter(x->x%2!=0).count();
		System.out.println(count);
	}
}