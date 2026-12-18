public class fib{
	static int i=0;
	public static String fibo(int first, int second, int n){
		if(i<n){
			i++;
			return(first+" "+fibo(second,first+second,n));
		}else{
			i=0;
			return "";
		}
	}public static void main(String[] args){
		System.out.println(fibo(0,1,10));
	}
}