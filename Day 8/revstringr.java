import java.util.*;
public class revstringr{
	public static String stringrev(String s){
		char[] c=s.toCharArray();
		if(c.length>0){
			return(c[c.length-1]+" "+stringrev(s.substring(0,c.length-1)));
		}else{
			return "";
		}
 	}public static void main(String[] args){
		System.out.println(stringrev("hello"));
	}
}