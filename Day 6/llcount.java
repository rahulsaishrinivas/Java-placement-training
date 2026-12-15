public class llcount{
	static class Node{
		int val;
		Node next;
		Node(int val){
			this.val=val;
			}
		}
	public static void main(String[] args){
		Node head=build(10,20,30,40);
		System.out.println(sum(head));
		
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
	}public static int sum(Node head){
		int sum=0;
		if(head==null){
			return 0;
		}
		else{
			Node cur=head;
			do{
				sum+=cur.val;
				cur=cur.next;
			}while(cur!=null);
		}return sum;
	}
}