public class nodecount{
	static class Node{
		int val;
		Node right;
		Node left;
		Node(int val){
			this.val=val;
		}
	}
	public static int count(Node root){
		if(root==null){
			return 0;
		}else{
			return 1+count(root.left)+count(root.right);
		}
	}public static void main(String[] args){
		Node root=new Node(10);
		Node l=new Node(20);
		Node r=new Node(30);
		Node r1=new Node(40);
		root.left=l;root.right=r;r.left=r1;
		System.out.println(count(root));
	}
}