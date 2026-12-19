public class bstadd{
	static class Node{
		int data;
		Node right;
		Node left;
		Node(int data){
			this.data=data;
		}
	}static void add(Node root,int val){
		if(root!=null){
			if(val<root.data){
				root.left=new Node(val);
			}else if(val>root.data){
				root.right=new Node(val);
			}
		}
	}static void walk(Node n){
		if(n==null) return;
		walk(n.left);
		System.out.println(n.data+" ");
		walk(n.right);
	}public static void main(String[] args){
		Node root= new Node(30);
		add(root,40);
		add(root,10);
		walk(root);
	}
}