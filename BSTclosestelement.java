import java.util.*;
public class BSTclosestelement {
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
    //  int MV=Integer.MAX_VALUE;

     public static Node closet(Node root,int k,int MV)
        {
            if(root==null)
            return null;

            int a=Math.abs(k-root.data);
            int b=Integer.MAX_VALUE,c=Integer.MAX_VALUE;
            if(root.left!=null)
            {
                b=Math.abs(k-root.left.data);
            }
             if(root.right!=null)
            {
                c=Math.abs(k-root.right.data);
            }
            MV=Math.min(MV,Math.min(a,Math.min(b,c)));
            if(MV==a)
            return root;
            else if(MV==b)
             return  closet(root.left,k,MV);
            else if(MV==c)
             return  closet(root.right,k,MV);

            return root;
        }
        public static void main(String args[])
        {
            int MV=Integer.MAX_VALUE;
            Node root=new Node(8);
            root.left=new Node(5);
            root.left.left=new Node(3);
            root.left.right=new Node(6);
            root.right=new Node(11);
            root.right.right=new Node(20);
            Node ans=closet(root,6,MV);
            System.out.println(ans.data);
        }
    
}
