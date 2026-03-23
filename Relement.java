import java.util.*;
import java.util.LinkedList;
class Relement {
    class ListNode {
        int data;
        ListNode next;
        public ListNode(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp=head;
        ListNode prev=head;
        while(temp!=null)
        {
            if(temp.val==val)
            {
                if(temp.next==null)
                {
                    prev.next=null;
                }
                else 
                {
                prev=temp;
                temp=temp.next.next;
                }
            }
            else
             { prev=temp;
            temp=temp.next;}
        }
        return head;
        
    }
}