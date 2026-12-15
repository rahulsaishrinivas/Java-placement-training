import java.util.Arrays;
public class llsum{
	static class Node{
		int val;
		Node next;
		Node(int val){
			this.val=val;
			}
		}
	public static void main(String[] args){
		Node head=build(11,20,31,40);
		System.out.println(Arrays.toString(sum(head)));
		
	}public static Node build(int... values){
		Node head=null;
		Node tail=null;
		for(int val:values){
			Node node= new Node(val);
			if(head==null){
				head=node;
			}else{
				tail.next=node;
			}tail=node;
		}
		return head;
	}public static int[] sum(Node head){
		int o=0;
		int e=0;
		if(head==null){
			return new int[] {o,e};
		}
		else{
			Node cur=head;
			do{
				if(cur.val%2==0){
					e+=cur.val;
					cur=cur.next;
				}else{
					o+=cur.val;
					cur=cur.next;
				}
			}while(cur!=null);
		}return new int[] {o,e};
	}
}