import java.util.*;
import java.util.LinkedList;
public class BINARYTREES {
    static class Node
    {
        int data;
        Node left;
        Node right; 
        Node(int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class Res
{
    public int value;
}
    static class BinaryTree
    {
        static int idx=-1;
        public static Node binary(int nodes[])
        {
            idx++;
            if(nodes[idx]==-1)
            {
                return null;
            }
            Node newnode=new Node(nodes[idx]);
            newnode.left=binary(nodes);
            newnode.right=binary(nodes);
            return newnode;
        }
    
        //PREORDER
        public static void preorder(Node root)
        {
            if(root==null)
            {
                System.out.print("-1");
                return;
            }
            System.out.print(root.data+",");
            preorder(root.left);
            preorder(root.right);
        }
        //INORDER
        public static void inorder(Node root)
        {
            if(root==null)
            {
                System.out.print("-1");
                return ;
            }
            inorder(root.left);
            System.out.print(root.data);
            inorder(root.right);
        }
        //POSTORDER
        public static void postorder(Node root)
        {
            if(root==null)
            return;
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.data);
        }
        //LEVELORDER
        public static void levelorder(Node root)
        {
            if(root == null)
            {
                return;
            }
            Queue<Node> q=new LinkedList<>();  
            q.add(root);
            q.add(null);
            while(!q.isEmpty())
            {
                Node currnode=q.remove();
                if(currnode==null)
                {
                    System.out.println();
                    if(q.isEmpty())
                   { 
                     break;
                   }
                    else
                    {
                        q.add(null);
                    }
                }
                else
                {
                    System.out.print(currnode.data+" ");
                    if(currnode.left!=null)
                    {
                        q.add(currnode.left);
                    }
                    if(currnode.right!=null)
                    {
                        q.add(currnode.right);
                    }
                }
            }    
        }
          //HEIGHT OF TREE
          public static int height(Node root)
          {
            if(root==null)
            return 0;
            int lh=height(root.left);
            int rh=height(root.right);
            return Math.max(lh,rh)+1;
          }
          ///COUNT OF TREE
          public static int count(Node root)
          {
            if(root==null)
            return 0;
            int lc=count(root.left);
            int rc=count(root.right);
            return lc+rc+1;
          }
          //SUM OF TREE
          public static int sum(Node root)
          {
            if(root==null)
            return 0;
            int leftsum=sum(root.left);
            int rightsum=sum(root.right);
            return leftsum+rightsum+root.data;
          }
          //DIAMETER OF A TREE(APPROACH 1)
          public static int diameter(Node root)
          {
            if(root==null)
            return 0;
            int ld=diameter(root.left);
            int lh=height(root.left);
            int rd=diameter(root.right);
            int rh=height(root.right);
            int selfdia=lh+rh+1;
            return Math.max(selfdia,(Math.max(ld,rd)));

          }
             //DIAMETER OF TREE(APPROACH 2)
             
            //  public static Info Diameter(Node root)
            //  {
            //     if(root==null)
            //     return new Info(0,0);
            //     Info li=Diameter(root.left);
            //     Info ri=Diameter(root.right);

            //     int dia=Math.max(li.height+ri.height+1,(Math.max(li.diameter,ri.diameter)));
            //     int h=Math.max(li.height,ri.height)+1;

            //     return new Info(dia,h);
            // //  }
            // public static void topview(Node root)
            // {
            //     Queue<Info> q=new LinkedList<>();
            //    HashMap<Integer,Node> map=new HashMap<>();
            //     int min=0,max=0;
            //     q.add(new Info(root,0));
            //     q.add(null);
            //     while(!q.isEmpty())
            //     {
            //         Info curr=q.remove();
            //         if(curr==null)
            //         {
            //             if(q.isEmpty())
            //             {
            //                 break;
            //             }
            //             else
            //             {
            //                 q.add(null);
            //             }
            //         }
            //         else
            //         {
            //             if(!map.containsKey(curr.hd))
            //             map.put(curr.hd,curr.node);

            //             if(curr.node.left!=null)
            //             {
            //                 q.add(new Info(curr.node.left,curr.hd-1));
            //                 min=Math.min(min,curr.hd-1);
            //             }

            //             if(curr.node.right!=null)
            //             {
            //                 q.add(new Info(curr.node.right,curr.hd+1));
            //                 max=Math.max(max,curr.hd+1);
            //             }
            //         }
            //     }
            //     for(int i=min;i<=max;i++)
            //     {
            //         System.out.println(map.get(i));
            //     }
            
            // }
            
//    static class Info
//              {
//                 Node node;
//                 int hd;
//                 Info(Node node,int hd)
//                 {
//                     this.node=node;
//                     this.hd=hd;
//                 }
//              }

        public static void klevel(Node root,int level,int k)
        {
            if(root==null)
            return;
            if(level==k)
            {
                System.out.print(root.data+" ");
                return;
            }
            klevel(root.left,level+1,k);
             klevel(root.right,level+1,k);
        } 
    
    public static int KAncestor(Node root,int n,int k)
    {
        if(root==null)
        return -1;
        if(root.data==n)
        return 0;
        int left=KAncestor(root.left,n,k);
        int right=KAncestor(root.right,n,k);
        if(left==-1 && right==-1)
        return -1;
        int max=Math.max(left,right);
        if(max+1==k)
        {
          System.out.println(root.data);
          
        }
        return max+1;
    }

    public static boolean univalued(Node root,int k)
    {
        if(root==null)
        return true;
       
        if(k!=root.data)
      {  return false;}
       

       boolean left=univalued(root.left,k);
       boolean right=univalued(root.right,k);

         return left&&right;

        
    }
    public static void Mirror(Node root)
    {
        if(root==null)
        return;
        
        Node L=root.left;
        Node R=root.right;

        if(L!=null && R!=null)
       {  Node temp=L.left;
        L.left=R.right;
        R.right=temp;

        temp=L.right;
        L.right=R.left;
        R.left=temp;}

       Mirror(root.left);
       Mirror(root.right);
    }
    public static void deletenodes(Node root,int x)
    {
        if(root==null)
        return;
        if(root.left==null && root.right==null)
        {
            if(root.data==x)
           {  root.data=-1;
            return;}
        }
        deletenodes(root.left,x);
        deletenodes(root.right,x);
        return;
    }

    public static int findmaxutil(Node node,Res res)
    {
        if(node==null)
        return 0;

        int l=findmaxutil(node.left,res);
        int r=findmaxutil(node.right,res);

        int maxsingle=Math.max(Math.max(l,r)+node.data,node.data);
        int maxtop=Math.max(maxsingle,l+r+node.data);
        res.value=Math.max(res.value,maxtop);
        return maxsingle;
    }
    public static int findmaxpath(Node root)
    {
           Res rs=new Res();
           rs.value=Integer.MIN_VALUE;
           findmaxutil(root,rs);
           return rs.value;

    }
  static  ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
// static ArrayList<Integer> l=new ArrayList<>();
    public static void duplicate(Node root)
    {
        if(root==null)
        return;
      ArrayList<Integer>  l=new ArrayList<>();
        l.add(root.data);
        if(root.left!=null)
        l.add(root.left.data);
        else
        l.add(-1);
        if(root.right!=null)
        l.add(root.right.data);
        else
        l.add(-1);
        if(arr.contains(l))
        System.out.println(l.get(0));
        arr.add(l);
        //  if(arr.contains(l))
        //  System.out.println(l.get(0));
        duplicate(root.left);
        duplicate(root.right);
        

        return;
    }

}





            
          public static void main(String args[])
    {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree bt=new BinaryTree();
        Node root=bt.binary(nodes);
      
      //  bt.levelorder(root);
       // System.out.println(bt.univalued(root,root.data));
       int temp=root.left.data;

       root.left.data=root.right.data;
       root.right.data=temp;
       bt.Mirror(root);
    //    int temp=root.left.data;

    //    root.left.data=root.right.data;
    //    root.right.data=temp;
   // System.out.println(root.left.data);
    // bt.deletenodes(root,4);
       bt.levelorder(root);
  // bt.duplicate(root);
    }
}
