import java.util.*;
public class Tries {
    static class Node{
        Node children[]=new Node[26];
        boolean eow=false;
        int freq;
        public Node()
        {
            for(int i=0;i<26;i++)
            {
                children[i]=null;
            }
            freq=1;
        }
    }
    public static Node root=new Node();
   public static void insert(String word)
   {
    Node curr=root;
    for(int i=0;i<word.length();i++)
    {
        if(curr.children[i]==null)
        {
            curr.children[i]=new Node();
        }
        else
        {
            curr.freq++;
        }
        curr=curr.children[i];
    }
    curr.eow=true;

   }
   
   public static boolean search(String key)
   {
    Node curr=root;
    for(int i=0;i<key.length();i++)
    {
        int idx=key.charAt(i)-'a';
        if(curr.children[idx]==null)
        {
            return false;
        }
        curr=curr.children[idx];
    }
    return true;
   }
   public static boolean wordbreak(String s)
   {
    if(s.length()==0)
    return true;

    for(int i=0;i<s.length();i++)
    {
        if(search(s.substring(0,i)) && wordbreak(s.substring(i)))
        {
            return true;
        }
    }
    return false;
   }

   public static void prefix(Node root,String ans)
   {
    if(root==null)
    return;

    if(root.freq==1)
    {
        System.out.println(ans);
        return;
    }

    for(int i=0;i<26;i++)
    {
        if(root.children[i]!=null)
        {
            prefix(root.children[i],ans+=(char)(i+'a'));
        }
    }
    return ;
   }

   public static int countnodes(Node root)
   {
    if(root==null)
    return 0;
    int count=0;
    for(int i=0;i<26;i++)
    {
        if(root.children[i]!=null)
        {
           count+=countnodes(root.children[i]);
        }
    }
    return count+1;
   }
    public static String ans="";

   public static void longestprefix(Node root,StringBuilder temp)
   {
    for(int i=0;i<root.children.length;i++)
    {
        if(root.children[i]!=null && root.eow==true)
        {
            temp.append((char)(i+'a'));
            if(temp.length()>ans.length())
            {
                ans=temp.toString();
            }
            longestprefix(root.children[i],temp);
            temp.deleteCharAt(temp.length()-1);
        }
    }
   }
    
}
