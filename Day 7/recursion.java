public class recursion{
	static int count=1;
	static int sum=0;
	static int sum(int n){
		sum=sum+count;
		count++;
		if(count<=n){
			sum(n);
		}return sum;
	}public static void main(String[] args){
		System.out.println(sum(5));
	}
}