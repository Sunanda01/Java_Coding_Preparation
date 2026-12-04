import java.util.*;
class Node{
    Node left, right;
    int data;
    Node(int x){
        left=null;
        data=x;
        right=null;
    }
}

class Tree{
    static void inOrder(Node root){
        Stack<Node> st=new Stack<Node>();
        Node curr=root;
        while(curr!=null || st.isEmpty()==false){
            while(curr!=null){
                st.push(curr);
                curr=curr.left;
            }
            curr=st.pop();
            System.out.print(curr.data+" ");
            curr=curr.right;
        }
    }

    static void preOrder(Node root){
        if(root==null) return;
        Stack<Node> st=new Stack<Node>();
        st.push(root);
        Node curr;
        while(st.isEmpty()==false){
            curr=st.pop();
            System.out.print(curr.data+" ");
            if(curr.right!=null) st.push(curr.right);
            if(curr.left!=null) st.push(curr.left);
        }
    }

    static void preOrder1(Node root){
    if(root == null) return;

    Stack<Node> st = new Stack<Node>();
    Node curr = root;

    while(curr != null || st.isEmpty() == false){
        while(curr != null){
            System.out.print(curr.data + " ");
            if(curr.right != null)
                st.push(curr.right);
            curr = curr.left;
        }
        if(st.isEmpty() == false)
            curr = st.pop();
    }
}
    static int height(Node root){
        if(root==null) return 0;
        return (Math.max(height(root.left),height(root.right))+1);
    }
}

class Main {
    public static void main(String[] args) {
        Node root=new Node(10);
        root.left=new Node(20);
        root.right=new Node(30);
        
        root.left.left=new Node(40);
        root.left.right=new Node(50);

        root.right.left=new Node(60);
        root.right.right=new Node(70);
        
        System.out.print("INORDER TRAVERSAL => ");
        Tree.inOrder(root);
        System.out.println();

        System.out.print("PRE_ORDER TRAVERSAL => ");
        Tree.preOrder(root);
        System.out.println();

        System.out.print("PRE_ORDER I TRAVERSAL => ");
        Tree.preOrder1(root);
        System.out.println();

        System.out.println("Height of Tree is => "+Tree.height(root));
    }
}

// Time Complexity => O(n), Space Complexity => O(n)