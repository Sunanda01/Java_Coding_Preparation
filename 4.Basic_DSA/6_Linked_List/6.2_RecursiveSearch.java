class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static int recursiveSearch(Node node, int num){
        if(node==null) return -1;
        if(node.data==num) return 1;
        else{
            int pos=recursiveSearch(node.next,num);
            if(pos==-1) return -1;
            else return (pos+1);
            
        }
    }        
}
class Main {
    public static void main(String[] args) {
        Node head=new Node(10);
        Node n1=new Node(20);
        Node n2=new Node(40);
        Node n3=new Node(30);
        head.next=n1;
        head.next.next=n2;
        head.next.next.next=n3;
        int pos1=LinkedList.recursiveSearch(head,30);
        System.out.println("position => "+pos1);
    }
}

// Time Complexity: O(n), Space Complexity: O(n) due to recursive stack space