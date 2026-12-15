public class llreverse{
	static class Node{
		int val;
		Node next;
		Node(int val){
			this.val=val;
			}
		}
	public static void main(String[] args){
		Node head=build(11,20,31,40);
		head=rev(head);
		display(head);
		
		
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
	}public static Node rev(Node head){
		Node prev=null;
		Node cur=head;
		while(cur!=null){
			Node next=cur.next;
			cur.next=prev;
			prev=cur;
			cur=next;
		}return prev;
	}public static void display(Node head){
		Node cur=head;
		while(cur!=null){
			System.out.print(cur.val+" ");
			cur=cur.next;
		}

	}
}