import java.util.*;
public class LinkedList {
    public class Node
    {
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
    public void addlast(int data)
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
    public void addmiddle(int idx,int data)
    {
        Node newnode=new Node(data);
        Node temp=head;
        int i=0;
        while(i<idx-1)
        { 
            temp=temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }
    //ITERATIVE APPROACH
    public  int searchkey(int key)
    {
        Node temp=head;
        int i=0;
        while(temp!=null)
        {
            if(temp.data==key)
            return i;
            temp=temp.next;
            i++;
        }
        return -1;
    }
    //RECCURSIVE APPROACH
    public int search(Node head,int key)
    {
        if(head==null)
        return -1;
        if(head.data==key)
        return 0;
        int idx=search(head.next,key);
        if(idx==-1)
        return -1;
        return idx+1;
    }
    public int finalsearch(int key)
    {
        return search(head,key);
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

    //Slow-Fast Approach
    public Node midfind(Node head)
    {
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
   }
   public boolean checkpallindrome()
   {
    Node mid=midfind(head);
    Node prev=null;
    Node curr=mid;
    Node next;
    while(curr!=null)
    {
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    Node left=head;
    Node right=prev;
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
   public Node getmid(Node head)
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
   public Node merge(Node head1,Node head2)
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
   public Node mergesort(Node head)
   {
    if(head==null||head.next==null)
    return head;
    //getmid
    Node mid=getmid(head);
    //left and right half divide
    Node righthead=mid.next;
    mid.next=null;
    Node left=mergesort(head);
    Node right=mergesort(righthead);
    //merge
    return merge(left,right);
   }


   public void zigzag(Node head)
   {
    Node mid=getmid(head);
    Node prev=null;
    Node curr=mid;
    Node next;
    while(curr!=null)
    {
       next=curr.next;
       curr.next=prev;
       prev=curr;
       curr=next;
    }
    Node Left=head;
    Node right=prev;
    Node nextL,nextR;
    while(Left!=null && right!=null)
    {
        nextL=Left.next;
        Left.next=right;
        nextR=right.next;
        right.next=nextL;
        Left=nextL;
        right=nextR;

    }
   }
   public Node removeElements(Node head, int val) {
    Node temp=head;
    Node prev=head;
    while(temp!=null)
    {
        if(temp.data==val)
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
public Node deleteMN(Node head,int M,int N)
{
    Node t1=head;
    int a=0;
    while(t1!=null)
    {
        a++;
        if(a==M)
        {
            Node prev=t1;
            int b=N;
            while(b!=0)
            {
                prev=prev.next;
                b--;
            }
            prev=prev.next;
            t1.next=prev;
            a=0;
        }
        t1=t1.next;
    }
    return head;
}
public Node swap(Node head,int x,int y)
{
    Node temp=head;
    Node prev=null,Node1=null;
    while(temp!=null)
    {
        if(temp.data==x)
        {
              Node1=temp;
              break;
        }
        prev=temp;
        temp=temp.next;
    }
    Node temp2=head;
    Node prev2=null,Node2=null;
    while(temp2!=null)
    {
        if(temp2.data==y)
        {
              Node2=temp2;
              break;
        }
        prev2=temp2;
        temp2=temp2.next;
    }
    prev.next=null;
    Node h1=Node2.next;
    Node2.next=null;

    Node p=null;
    Node curr=Node1;
    Node next;
    while(curr!=null)
    {
        next=curr.next;
        curr.next=p;
        p=curr;
        curr=next;
    }
     prev.next=p;
     Node1.next=h1;
    
    return head;
}
public static Node recorder(Node head_,Node head)
{
    if(head_.next==null)
    return head;
    else if(head_.next.next==null)
    return head;
    Node temp=head_;
    Node prev=null;
    while(temp.next!=null)
    {
        prev=temp;
        temp=temp.next;
    }
    prev.next=null;
    Node a=head_.next;
    head_.next=null;
   head_.next=temp;
   temp.next=a;
    return recorder(a,head);
}
public Node merge_(Node list1, Node list2) {
    if (list1 == null) {
        return list2;
    }
    if (list2 == null) {
        return list1;
    }

    Node head; // The merged list's head

    if (list1.data < list2.data) {
        head = list1;
        list1 = list1.next;
    } else {
        head = list2;
        list2 = list2.next;
    }

    Node current = head;

    while (list1 != null && list2 != null) {
        if (list1.data < list2.data) {
            current.next = list1;
            list1 = list1.next;
        } else {
            current.next = list2;
            list2 = list2.next;
        }
        current = current.next;
    }

    // Connect the remaining part of the list
    if (list1 != null) {
        current.next = list1;
    } else {
        current.next = list2;
    }

    return head;
}
    public static void main(String args[])
    {
        LinkedList l1=new LinkedList();
        LinkedList l2=new LinkedList();
        l1.addfirst(5);
        l1.addfirst(4);
        l1.addfirst(1);
       // l1.addfirst(4);
       // l2.addfirst(1);
        l2.addfirst(4);
        l2.addfirst(3);
        l2.addfirst(1);
       // l1.addfirst(5);
      //  l1.addfirst(6);
       // l1.addfirst(7);
       // l1.addfirst(8);
       // l1.print();
      // l1.head=l1.mergesort(l1.head);
      //l1.print();
        //System.out.println(l1.checkpallindrome());
       // l1.zigzag(l1.head);
        //l1.print();
        l1.head=l1.merge(l1.head,l2.head);
        l1.print();

    }
}
