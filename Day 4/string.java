import java.util.*;
public class string{
	public static void main(String[] args){
		/*String s1=new String("Java");
		StringBuffer s2=new StringBuffer("Python");
		StringBuilder s3=new StringBuilder("SQL");
		System.out.println("s1: "+s1);
		System.out.println("s2: "+s2);
		System.out.println("s3: "+s3);
		String s=String.join("-",s1,s2,s3);
		System.out.println(s);
		System.out.println(s.repeat(3));
		System.out.println(s.isBlank());
		String t= new String("    ");
		System.out.println(t.isBlank());
		System.out.println(t.isEmpty()); -- 1st program*/


		/*String a="    Hello good morning we are learning java    ";
		String[] res=a.split(" ");
		char[] out=a.toCharArray();
		System.out.println(Arrays.toString(res));
		System.out.println(Arrays.toString(out));
		System.out.println(a.replaceAll("[e]",""));
		System.out.println(a.replace("e","a"));
		System.out.println("strip: "+a.strip());
		System.out.println("leftstrip: "+a.stripLeading());
		System.out.println("rightstrip: "+a.stripTrailing()); -- 2nd program*/


		/*String s="Java Programming";
		String t="Java";
		String u="jAVA pROGRAMMING";
		System.out.println(s);
		System.out.println(s.length());
		System.out.println(s.charAt(0));
		System.out.println(t.equals(s));
		System.out.println(t.equals(s.substring(0,4)));
		System.out.println(s.equalsIgnoreCase(u));
		System.out.println(s.compareTo(u));
		System.out.println(s.indexOf("a"));
		System.out.println(s.lastIndexOf("a"));
		System.out.println(s.startsWith("J"));
		System.out.println(s.endsWith("g"));
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase()); -- 3rd program*/

		/*String s="hello";
		String result="";
		for(int i=s.length()-1;i>=0;i--){
			result+=s.charAt(i);
		}
		System.out.println(result); -- 4th program*/

		String s="hello";
		char[] a=s.toCharArray();
		int i=0;
		int j=a.length-1;
		while(i<j){
			char temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;
		}System.out.println(a);
	}
}