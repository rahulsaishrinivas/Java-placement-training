public class recursion{
	static int i=1;
	public static String even(int n){
		if(i<=n){
			if(i%2==0){
				return(i+++" "+even(n));
			}else{
				i++;
				return(even(n));
			}
		}else{
			i=1;
			return "";
		}
	}public static String odd(int n){
		if(i<=n){
			if(i%2!=0){
				return(i+++" "+odd(n));
			}else{
				i++;
				return(odd(n));
			}
		}else{
			i=1;
			return "";
		}
	}public static String eveng(int n){
		if(n>0){
			if(n%2==0){
				return(n+" "+eveng(n-1));
			}else{
				return(eveng(n-1));
			}
		}else{
			return "";
		}
	}public static String oddg(int n){
		if(n>0){
			if(n%2!=0){
				return(n+" "+oddg(n-1));
			}else{
				return(oddg(n-1));
			}
		}else{
			return "";
		}
	}static int x=1;
	public static String mult(int n){
		if(x<=10){
			int m=x*n;
			return(n+"X"+x+++"="+m+"\n"+mult(n));
		}else{
			x=1;
			return "";
		}
	}static int y=10;
	public static String multg(int n){
		if(y>0){
			int m=y*n;
			return(n+"X"+y--+"="+m+"\n"+multg(n));
		}else{
			y=10;
			return "";
		}
	}
	public static void main(String[] args){
		String s=even(10);
		System.out.println(s);
		s=odd(10);
		System.out.println(s);
		s=eveng(10);
		System.out.println(s);
		s=oddg(10);
		System.out.println(s);
		s=mult(3);
		System.out.println(s);
		s=multg(3);
		System.out.println(s);
	}
}