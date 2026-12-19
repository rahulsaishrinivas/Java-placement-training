public class internalnode{
	static class Node{
		int val;
		Node right;
		Node left;
		Node(int val){
			this.val=val;
		}
	}
	public static int internal(Node root){
		if(root!=null){
			if(root.left==null && root.right==null){
				return 0;
			}else{
				return 1 + internal(root.right)+internal(root.left);
			}
		}return 0;
	}public static void main(String[] args){
		Node root=new Node(10);
		Node l=new Node(20);
		Node r=new Node(30);
		Node ll=new Node(40);
		Node rl=new Node(50);
		Node lr=new Node(60);
		root.left=l;root.right=r;r.left=lr;l.left=ll;l.right=rl;
		System.out.println(internal(root));
	}
}