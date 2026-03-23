import java.util.*;
public class BSTlargest {
    static class Node{
        int data;
        Node left;
        Node right;
       public Node(int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
   static class info
    {
       boolean isBST;
       //int size;
       int sum;
       int min;
       int max;
        public info(boolean isBST,int sum,int min,int max)
       {
        this.isBST=isBST;
        this.sum=sum;
        this.min=min;
        this.max=max;
       }
    }
    public static int bstsum=0;
    public static info MaxBST(Node root)
    {
        if(root==null)
        return new info(true,0,Integer.MAX_VALUE,Integer.MIN_VALUE);

        info leftinfo=MaxBST(root.left);
        info rightinfo=MaxBST(root.right);
       int sum=leftinfo.sum+rightinfo.sum+root.data;
        int min=Math.min(root.data,(Math.min(leftinfo.min,rightinfo.min)));
        int max=Math.max(root.data,(Math.max(leftinfo.max,rightinfo.max)));

        if(root.data<=leftinfo.max || root.data>=rightinfo.min)
         return new info(false,sum,min,max);
        
         if(leftinfo.isBST && rightinfo.isBST)
         {
            bstsum=Math.max(sum,bstsum);
            return new info(true,sum,min,max);
         }

         return new info(false,sum,min,max);
    }
    public static void main(String args[])
    {
        Node root=new Node(5);
        root.left=new Node(9);
        root.left.left=new Node(6);
        root.left.left.left=new Node(8);
         root.left.left.right=new Node(7);

        root.right=new Node(2);
        //root.right.left=new Node(45);
        root.right.right=new Node(3);
        // root.right.right.left=new Node(65);
        // root.right.right.right=new Node(80);

        info Info=MaxBST(root);
        System.out.println(bstsum);
    }
}
