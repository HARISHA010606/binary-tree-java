import java.util.LinkedList;
import java.util.Queue;
class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
        left=right=null;
    }
}
class BinaryTree{
    Node root;
    void preorder(Node node){
        if(node==null)return;
        System.out.print(node.data+"");
        preorder(node.left);
        preorder(node.right);
    }
    void inorder(Node node){
        if(node==null)return;
        inorder(node.left);
        System.out.print(node.data+"");
        inorder(node.right);
    }
    void postorder(Node node){
        if(node==null)return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data+"");
        }
        void levelOrder(){
            if(root==null)return;
            Queue<Node>q=new LinkedList<>();
            q.add(root);
            while (!q.isEmpty()){
                Node curr=q.poll();
                System.out.print(curr.data+"");
                if(curr.left!=null)q.add(curr.left);
                if(curr.right!=null)q.add(curr.right);
            }
        }
        public static void main(String []args){
            BinaryTree tree=new BinaryTree();
            tree.root=new Node(1);
            tree.root.left=new Node(2);
            tree.root.right=new Node(3);
            tree.root.left.left=new Node(4);
            tree.root.left.right=new Node(5);
            tree.root.right.left=new Node(6);
            tree.root.right.right=new Node(7);
            System.out.print("Preorder:");
            tree.preorder(tree.root);
            System.out.println();
            System.out.print("Inorder:");
            tree.inorder(tree.root);
            System.out.println();
            System.out.print("Postorder:");
            tree.postorder(tree.root);
            System.out.println();
            System.out.print("Level Order:");
            tree.levelOrder();
        }
}
