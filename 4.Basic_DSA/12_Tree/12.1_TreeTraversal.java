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
        if(root!=null){
            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);
        }
    }

    static void preOrder(Node root){
        if(root!=null){
            System.out.print(root.data+" ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    static void postOrder(Node root){
        if(root!=null){
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data+" ");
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

        System.out.print("POST_ORDER TRAVERSAL => ");
        Tree.postOrder(root);
        System.out.println();

        System.out.println("Height of Tree is => "+Tree.height(root));
    }
}

// Time Complexity: O(n), Space Complexity: O(h) where h is the height of the tree (due to recursion stack).