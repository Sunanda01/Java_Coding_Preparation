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
    static void printKDist(Node root, int k){
        if(root!=null) return;
        else if(k==0) System.out.print(root.data+" ");
        else{
            printKDist(root.left,k--);
            printKDist(root.right,k--);
        }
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

       int k=2;
       System.out.print("Element at "+k+ " level => ");
       Tree.printKDist(root,k); 
    }
}

// Time Complexity => O(n), Space Complexity => O(h) 