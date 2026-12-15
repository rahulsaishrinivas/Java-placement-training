public class llmerge{
	static class Node{
		int val;
		Node next;
		Node(int val){
			this.val=val;
			}
		}
	public static void main(String[] args){
		Node head1=build(10,20,30,40);
		Node head2=build(5,10,25,30,35);
		Node head3=merge(head1,head2);
		display(head3);
		
		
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
	}public static Node merge(Node head1, Node head2){
		Node cur1=head1;
		Node cur2=head2;
		Node head3=null;
		Node tail3=null;
		while(cur1!=null && cur2!=null){
			if(head3==null){
				if(cur1.val<cur2.val){
					head3=cur1;
					tail3=cur1;
					cur1=cur1.next;
				}else{
					tail3=cur2;
					head3=cur2;
					cur2=cur2.next;
				}				
			}else{
				if(cur1.val<cur2.val){
					tail3.next=cur1;
					tail3=cur1;
					cur1=cur1.next;
				}else{
					tail3.next=cur2;
					tail3=cur2;
					cur2=cur2.next;
				}
			}
		}if(cur1!=null){
    			tail3.next=cur1;
		}
		if(cur2!=null){
    			tail3.next=cur2;
		}
		return head3;
	}public static void display(Node head){
		Node cur=head;
		while(cur!=null){
			System.out.println(cur.val+" ");
			cur=cur.next;
		}

	}
}