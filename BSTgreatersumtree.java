import java.util.*;
public class BSTgreatersumtree {
    static class Node
    {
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
  public static int sum(Node root)
  {
    if(root==null)
    return 0;
    int leftsum=sum(root.left);
    int rightsum=sum(root.right);
    return leftsum+rightsum+root.data;

  }
   public static int s=0;
  public static Node greatersum(Node root,int sum)
  {
     if(root==null)
     return root;
     greatersum(root.left,sum);
     s+=root.data;
     root.data=sum-s+root.data;
     greatersum(root.right,sum);

     return root;
  }
//   public static int s=0;
  public static void inorder(Node root)
  {
    if(root==null)
    return ;
    inorder(root.left);
    System.out.println(root.data);
    inorder(root.right);


  }
    public static void main(String args[])
    {
       
        Node root=new Node(3);
        root.left=new Node(2);
        root.left.left=new Node(1);
       // root.left.right=new Node(4);
        root.right=new Node(4);
        //root.right.left=new Node(6);
        //root.right.right=new Node(8);

        int sum=sum(root);
        root=greatersum(root,sum);
        //System.out.println(root.right.data);
        inorder(root);
        

    }

    
}
// if(root==null)
//         return null;
//         convertBST(root.right);
//         sum+=root.val;
//         root.val=sum;
//         convertBST(root.left);
//         return root;

