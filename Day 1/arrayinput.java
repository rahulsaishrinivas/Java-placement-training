import java.util.Scanner;
import java.util.Arrays;
public class arrayinput{
	public static void main(String[] args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int[] nums= new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter element:");
			int a=sc.nextInt();
			nums[i]=a;
		}for(int i:nums){
			System.out.print(i+" ");
		}
	}
}