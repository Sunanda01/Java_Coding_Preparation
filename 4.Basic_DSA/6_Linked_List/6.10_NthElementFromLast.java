class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static Node insertEnd(Node head, int num){
        Node newNode=new Node(num);
        Node curr=head;
        if(head==null)
            return newNode;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=newNode;
        return head;
    }    
    public static void printNFromEnd(Node head, int n){
        if(head==null)
            return;
        Node second=head, first=head;
        for(int i=0;i<n;i++){
            if(first==null)
                return;
            first=first.next;
        }
        
        while(first!=null){
            second=second.next;
            first=first.next;
        }
        System.out.println("\n"+ n +" value from last is "+second.data);
    }
    public static void printList(Node node){
        Node curr=node;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
    }
}
class Main {
    public static void main(String[] args) {
        Node head=null;
        head=LinkedList.insertEnd(head,10);
        head=LinkedList.insertEnd(head,20);
        head=LinkedList.insertEnd(head,25);
        head=LinkedList.insertEnd(head,30);
        head=LinkedList.insertEnd(head,35);
        LinkedList.printList(head);
        LinkedList.printNFromEnd(head,3);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)