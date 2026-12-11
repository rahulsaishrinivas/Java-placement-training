import java.util.*;
public class arrayposnegzer{
	public static void main(String[] args){
		int p=0;
		int ne=0;
		int z=0;
		System.out.println("Size:");
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr= new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Element");
			arr[i]=sc.nextInt();
		}
		for(int i:arr){
			if(i>0){
				p++;
			}else if(i<0){
				ne++;
			}else{
				z++;
			}
		}System.out.println("Positive:"+p);
		 System.out.println("Negative:"+ne);
		 System.out.println("Zero:"+z);
	}
}