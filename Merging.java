import java.util.*;
import java.util.LinkedList;
public class Merging {
    public class Node{
        int data;
        Node next;
        public Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public void addfirst(int data)
    {
       Node newnode=new Node(data);
       if(head==null)
        {
            head=tail=newnode;
            return;
        }
       newnode.next=head;
       head=newnode;
    }
    public void print()
    {
        Node temp=head;
        if(head==null)
        {
            System.out.println("null");
            return;
        }
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp=temp.next;
     }
        System.out.print("null");
        System.out.println();
    }
    private Node getmid(Node head)
    {
        Node slow=head;
        Node fast=head.next;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    private Node merge(Node head1,Node head2)
    {
        Node mergeLL=new Node(-1);
        Node temp=mergeLL;
        while(head1!=null && head2!=null)
        {
            if(head1.data<=head2.data)
            {
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }
            else
            {
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while(head1!=null)
        {
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while(head2!=null)
        {
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergeLL.next;
    }
    public  Node mergesort(Node head){
        Node mid=getmid(head);
        Node righthead=mid.next;
        mid.next=null;
        Node left=mergesort(head);
        Node right=mergesort(righthead);
        return merge(left,right);
    }
    public static void main(String args[])
    {
         Merging mg=new Merging();
        mg.addfirst(1);
        mg.addfirst(2);
        mg.addfirst(3);
        mg.addfirst(4);
        mg.addfirst(5);
        mg.print();
        mg.head=mg.mergesort(mg.head);
        mg.print();
        


    }
    
}
