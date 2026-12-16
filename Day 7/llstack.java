public class llstack{
	static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
		}
	}
	static Node top=null;
	static int count=0;
	static void push(int x){
		Node n=new Node(x);
		n.next=top;
		top=n;
		count++;
	}static void pop(){
		if(top==null){
			System.out.println("Stack empty");
			return;
		}else{
			System.out.println("popped "+top.data);
			top=top.next;
			count--;
		}
	}static void peek(){
		if(top==null) System.out.println("Stack empty");
		else System.out.println("Top:"+top.data);
	}
	static Boolean isEmpty() {return top==null;}
	static int size() {return count;}
	static void display(){
		Node cur=top;
		while(cur!=null){
			System.out.print(cur.data+" ");
			cur=cur.next;
		}System.out.println();
	}public static void main(String[] args){
		push(10);push(20);push(30);
		display();peek();pop();System.out.println(size());System.out.println(isEmpty());
		
	}
}