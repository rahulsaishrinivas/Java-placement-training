public class llmax{
	static class Node{
		int val;
		Node next;
		Node(int val){
			this.val=val;
			}
		}
	public static void main(String[] args){
		Node head=build(11,20,31,40);
		System.out.println(max(head));
		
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
	}public static int max(Node head){
		int m=head.val;
		if(head==null){
			return 0;
		}
		else{
			Node cur=head;
			do{
				if(cur.val>m){
					m=cur.val;
				}cur=cur.next;
			}while(cur!=null);
		}return m;
	}
}