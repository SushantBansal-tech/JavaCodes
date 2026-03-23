import java.util.*;
import java.util.LinkedList;
public class Sushant_1 {
    public class ListNode{
        int data;
        ListNode next;
        public  ListNode(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static ListNode head;
    public static ListNode tail;
public static  ListNode getmid(ListNode head)
{
    ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;

}
    public static boolean isPalindrome() {
        //if(head==null || head.next==null)
        //return true;
        
        ListNode mid=getmid(head);
        //ListNode righthead=mid;
        ListNode prev=null;
        ListNode curr=mid;
        ListNode next;
        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode left=head;
       ListNode right=prev;
        while(right!=null)
        {
            if(left.data!=right.data)
            {
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;
    }
    public static void main(String args[])
    {
       LinkedList<Integer> l1=new LinkedList<>();
        l1.addFirst(1);
        l1.addFirst(2);
        l1.addFirst(3);
        l1.addFirst(4);
        boolean ans=isPalindrome();
        System.out.println(ans);
        
    }
}