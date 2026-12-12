import java.util.*;
public class patterns{
	public static void main(String[] args){
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(i+" ");
			}
		}System.out.println("");
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(j+" ");
			}
		}System.out.println("");
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(Character.toString(64+i)+" ");
			}
		}System.out.println("");
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(Character.toString(64+j)+" ");
			}
		}System.out.println("");
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(Character.toString(96+i)+" ");
			}
		}System.out.println("");
		for(int i=1;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=4;j++){
				System.out.print(Character.toString(96+j)+" ");
			}
		}System.out.println("");
		for(int i=4;i>0;i--){
			System.out.println("");
			for(int j=4;j>0;j--){
				System.out.print(i+" ");
			}
		}System.out.println("");
		for(int i=4;i>0;i--){
			System.out.println("");
			for(int j=4;j>0;j--){
				System.out.print(j+" ");
			}
		}System.out.println("");
		for(int i=0;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=i;j++){
				System.out.print(j+" ");
			}
		}System.out.println("");
		for(int i=0;i<=4;i++){
			System.out.println("");
			for(int j=1;j<=i;j++){
				System.out.print(i+" ");
			}
		}System.out.println("");
		for(int i=4;i>0;i--){
			System.out.println("");
			for(int j=i;j>0;j--){
				System.out.print(i+" ");
			}
		}System.out.println("");
		for(int i=4;i>0;i--){
			System.out.println("");
			for(int j=i;j>0;j--){
				System.out.print(j+" ");
			}
		}
	}
}