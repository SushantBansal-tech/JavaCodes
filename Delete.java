import java.util.*;
public class Delete {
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
    public static void deletenode(Node node)
    {
        Node nn=node.next;
        node.data=nn.data;
        node.next=node.next.next;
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
    }
    public static void main(String args[])
    {
        Delete d=new Delete();
        d.addfirst(1);
        d.addfirst(2);
        d.addfirst(3);
        d.addfirst(4);
        d.addfirst(5);
        Node node=head.next.next;
        deletenode(node);
        d.print();

        
    }
    
}









