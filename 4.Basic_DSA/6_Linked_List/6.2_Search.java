public class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static int search(Node node, int num){
        Node curr=node;
        int pos=1;
        while(curr!=null){
            if(curr.data==num)
                return pos;
            else{
                pos++;
                curr=curr.next;
            }
        }
        return -1;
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
        int pos=LinkedList.search(head,30);
        System.out.println("position => "+pos);
    }
} 

// Time Complexity: O(n), Space Complexity: O(1)