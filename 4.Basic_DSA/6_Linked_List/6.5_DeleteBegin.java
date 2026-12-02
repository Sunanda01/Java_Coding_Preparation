class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static Node insertBegin(Node node, int num){
        Node curr=new Node(num);
        curr.next=node;
        return curr;
    }       
    public static void printList(Node node){
        Node curr=node;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
    }
    public static Node deleteBegin(Node head){
        if(head==null || head.next==null) return null;
        head=head.next;
        return head;    
   }        
}
class Main {
    public static void main(String[] args) {
        Node head=null;
        head=LinkedList.insertBegin(head,30);
        head=LinkedList.insertBegin(head,40);
        head=LinkedList.insertBegin(head,20);
        head=LinkedList.insertBegin(head,10);
        head=LinkedList.insertBegin(head,5);
        LinkedList.printList(head);
        System.out.println();
        head=LinkedList.deleteBegin(head);
        LinkedList.printList(head);    
    }
}

// Time Complexity: O(1), Space Complexity: O(1)