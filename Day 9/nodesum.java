public class nodesum{
	static class Node{
		int val;
		Node right;
		Node left;
		Node(int val){
			this.val=val;
		}
	}
	public static int sum(Node root){
		if(root!=null){
			return root.val+sum(root.left)+sum(root.right);
		}else{
			return 0;
		}
	}public static void main(String[] args){
		Node root=new Node(10);
		Node l=new Node(20);
		Node r=new Node(30);
		Node ll=new Node(40);
		Node rl=new Node(50);
		Node lr=new Node(60);
		root.left=l;root.right=r;r.left=lr;l.left=ll;l.right=rl;
		System.out.println(sum(root));
	}
}