import java.util.Scanner;
import java.util.Arrays;
public class arrayavg{
	public static void main(String[] args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int sum=0;
		int[] nums= new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter element:");
			int a=sc.nextInt();
			nums[i]=a;
		}for(int i:nums){
			sum=sum+i;
		}
		int avg=sum/n;
		System.out.println(avg);
	}
}