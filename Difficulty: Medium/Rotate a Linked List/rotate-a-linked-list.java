/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    public Node rotate(Node head, int k) {
        // code here
        Node curr=head;
        int size=0;
        while(curr!=null){
            size++;
            curr=curr.next;
        }
        k=k%size;
        if(k==0) return head;
        Node prevhead=head;
        curr=head;
        int cnt=0;
        Node prev=null;
        while(cnt!=k){
            cnt++;
            prev=curr;
            curr=curr.next;
        }
        Node newhead=curr;
        prev.next=null;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=prevhead;
        return newhead;
    }
}