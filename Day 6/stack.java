import java.util.Arrays;
public class stack{
	static int[] stack= new int[100];
	public static int[] push(int x){
		int top=0;
		for(int i=stack.length-1;i>top;i--){
			stack[i]=stack[i-1];
		}stack[top]=x;
		top++;
		return stack;
	}public static int[] pop(){
		for(int i=0;i<stack.length-1;i++){
			stack[i]=stack[i+1];
		}return stack;
	}public static void main(String[] args){
		push(10);
		System.out.println(Arrays.toString(stack));
		push(20);
		System.out.println(Arrays.toString(stack));
		push(30);
		System.out.println(Arrays.toString(stack));
		pop();
		System.out.println(Arrays.toString(stack));
	}
}