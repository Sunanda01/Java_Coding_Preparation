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
    static void printLevel(Node root){
        if(root==null)
            return;
        Queue<Node> q=new LinkedList<Node>();
        q.add(root);
        while(q.isEmpty()==false){
            Node res=q.poll();
            System.out.print(res.data+" ");
            if(res.left!=null)
                q.add(res.left);
            if(res.right!=null)
                q.add(res.right);
        }
    }
    static int size(Node root){
        if(root==null) return 0;
        return (size(root.left)+size(root.right)+1);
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

        Tree.printLevel(root); 
        System.out.println("\nSize is => "+Tree.size(root));
    }
}

// Time Complexity => O(n), Space Complexity => O(n)