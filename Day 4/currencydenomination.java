import java.util.Scanner;
public class currencydenomination{
	public static void main(String[] args){
		/*Scanner sc= new Scanner(System.in);
		int a=sc.nextInt();
		System.out.println("500----------->"+a/500);a=a%500;
		System.out.println("200----------->"+a/200);a=a%200;
		System.out.println("100----------->"+a/100);a=a%100;
		System.out.println("50----------->"+a/50);a=a%50;
		System.out.println("20----------->"+a/20);a=a%20;
		System.out.println("10----------->"+a/10);a=a%10;
		System.out.println("5----------->"+a/5);a=a%5;
		System.out.println("2----------->"+a/2);a=a%2;
		System.out.println("1----------->"+a/1); -- 1st program*/

		Scanner sc=new Scanner(System.in);
		int total=0;
		System.out.println("No. of 500 notes:");
		total=total+500*sc.nextInt();
		System.out.println("No. of 200 notes:");
		total=total+200*sc.nextInt();
		System.out.println("No. of 100 notes:");
		total=total+100*sc.nextInt();
		System.out.println("No. of 50 notes:");
		total=total+50*sc.nextInt();
		System.out.println("No. of 20 notes:");
		total=total+20*sc.nextInt();
		System.out.println("No. of 10 notes:");
		total=total+10*sc.nextInt();
		System.out.println("No. of 5 notes:");
		total=total+5*sc.nextInt();
		System.out.println("No. of 2 notes:");
		total=total+2*sc.nextInt();
		System.out.println("No. of 1 notes:");
		total=total+sc.nextInt();
		System.out.println(total);
	}
}