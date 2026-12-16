import java.util.*;
public class arrayrev{
	static int[] reverse(int[] arr){
		Stack<Integer> s=new Stack<>();
		for(int i:arr)s.push(i);
		int i=0;
		int[] ans=new int[arr.length];
		while (!s.isEmpty()){
			ans[i]=s.pop();
			i++;
		};
		return ans;
	}
	public static void main(String[] args){
		int[] arr={10,20,30};
		System.out.println(Arrays.toString(reverse(arr)));
	}
}