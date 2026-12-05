class Node{
    Node left, right;
    int data;
    Node(int x){
        left=null;
        data=x;
        right=null;
    }
}

class BST{
    static Node insert(Node root, int x){
        if (root==null) return new Node(x);
        else if(root.data>x) 
            root.left=insert(root.left,x);
        else
            root.right=insert(root.right,x);
        return root;
    }

    static void inOrder(Node root){
        if(root!=null){
            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);
        }
    }

    static boolean search(Node root, int x){
        if (root==null) return false;
        else if(root.data==x) return true;
        else if(root.data>x) 
            return search(root.left,x);
        else
            return search(root.right,x);
    }
}

class Main {
    public static void main(String[] args) {
        Node root=null;
        root=BST.insert(root,10);
        root=BST.insert(root,20);
        root=BST.insert(root,30);
        root=BST.insert(root,40);
        root=BST.insert(root,50);
        root=BST.insert(root,60);
        root=BST.insert(root,70);

        System.out.print("INORDER TRAVERSAL => ");
        BST.inOrder(root);
        System.out.println();
        
        int ele=90;
        System.out.println("Is "+ele+" present =>  "+BST.search(root,ele));
    }
}

// Time Complexity => O(n), Space Complexity => O(h) where h is the height of the tree (due to recursion stack).