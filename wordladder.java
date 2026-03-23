import java.util.*;
public class wordladder {
  public static void main(String args[])
  {
    String words[]={"hot","cog","dog","tot","hog","hop","pot","dot"};
    String start="hot";
    String target="dog";
    boolean vis[]=new boolean[words.length];
    for(int i=0;i<words.length;i++)
    {
        if(words[i].equals(start))
        {
            vis[i]=true;
            break;

        }
    }
    Queue<String> q=new ArrayDeque<>();
   
    int s=target.length();
    q.add(start);
    int ans=0;
    while(!q.isEmpty() &&  q.peek()!=target)
    {
        String curr=q.remove();
        System.out.println(curr);
        for(int i=0;i<words.length;i++)
        {
            String word=words[i];
            int c=0;
            int diff=0;
            if(!vis[i])
           { for(int j=0;j<s;j++)
            {
                char ch1=curr.charAt(j);
                char ch2=word.charAt(j);
                diff=ch2-ch1;
                if(diff!=0)
                c++;
            }
            if(c==1)
            {
                if(q.size()==0)
             {  q.add(word);
            ans++;}
                vis[i]=true;
                if(word.equals(target))
                {
                    q.remove();
                    q.add(word);
                }
            }
          }
        }
    }
    System.out.println(target);
    // if(ans==0)
    // System.out.println(ans);
    // else
    // System.out.println(ans+1);
  }
    
}
