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
    
    public static Node insetPos(Node head, int pos, int ele){
        Node temp=new Node(ele);
        Node curr=head;
        if(pos==1){
            temp.next=head;
            return temp;
        }
        for(int i=1;i<=pos-2 && curr != null;i++)
            curr=curr.next;
        if(curr==null) return head;
        temp.next=curr.next;
        curr.next=temp;
        return head;
    }
    
    public static void printList(Node node){
        if(node==null){
            System.out.println("NULL");
            return;
        }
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
        head=LinkedList.insertBegin(head,30);
        head=LinkedList.insertBegin(head,40);
        head=LinkedList.insertBegin(head,20);
        head=LinkedList.insertBegin(head,10);
        head=LinkedList.insertBegin(head,5);
        LinkedList.printList(head);
        System.out.println();
        Node head1=LinkedList.insetPos(head,6,3);
        LinkedList.printList(head1);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)