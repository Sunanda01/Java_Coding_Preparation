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
        Node temp=new Node(x);
        Node parent=null, curr=root;
        while(curr!=null){
            parent=curr;
            if(curr.data>x)
                curr=curr.left;
            else if(curr.data<x)
                curr=curr.right;
            else return root;
        }
        if(parent==null) return temp;
        if(parent.data>x) parent.left=temp;
        else parent.right=temp;
        return root;
    }

    static void inOrder(Node root){
        if(root!=null){
            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);
        }
    }

    static Node floor(Node root, int x){
        Node res=null;
        while(root!=null){
            if(root.data>x)
                root=root.left;
            else if(root.data<x){
                res=root;
                root=root.right;
            }
            else return root;
        }
        return res;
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

        int ele=5;
        Node res=BST.floor(root,ele);
        if(res == null) 
            System.out.println("No Floor");
        else
            System.out.println("Floor of "+ele+" is => "+res.data);
    }
}

// Time Complexity => O(n), Space Complexity => O(h) where h is the height of the tree (due to recursion stack).