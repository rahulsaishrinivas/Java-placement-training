import java.util.Stack;
public class parenthesis{
	static Boolean isValid(String text){
		Stack<Character> s=new Stack<>();
		for(char c:text.toCharArray()){
			if(c=='(' || c=='[' || c=='{')s.push(c);
			else{
				if(s.isEmpty())return false;
				char open=s.pop();
				if(c==')' && open!='(')return false;
				if(c=='}' && open!='{')return false;
				if(c==']' && open!='[')return false;
			}
		}
		return s.isEmpty();
	}public static void main(String[] args){
		System.out.println(isValid("{([])}"));
		System.out.println(isValid("{({[])}"));
	}
}