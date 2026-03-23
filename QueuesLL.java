import java.util.*;
public class QueuesLL {
    static class Node
    {
        int data;
        Node next;
        Node(int data)
        {
           this.data=data;
           this.next=null;
        }
    }
    static class QueueB
    {
         static Node head=null;
         static Node tail=null;
        public static boolean isEmpty()
        {
            return (head==null && tail==null);
        }
        public static void add(int data)
        {
            Node newnode=new Node(data);
            if(head==null)
            {
                head=tail=newnode;
                return;
            }
            tail.next=newnode;
            tail=newnode;
        }
        public static int remove()
        {
            if(isEmpty())
            {
                System.out.println("empty");
                return -1;
            }
            int front=head.data;
            if(tail==head)
            {
                head=tail=null;
            }
            else
            {
                head=head.next;
            }
            return front;
        }
    }
    public static void main(String args[])
    {
        QueueB q=new QueueB();
        q.add(1);
        q.add(2);
        System.out.println(q.remove());
        System.out.println(q.remove());
    }

    
}
