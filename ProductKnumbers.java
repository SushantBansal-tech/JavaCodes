import java.util.*;
public class ProductKnumbers {
    public static void main(String args[])
    {
        Queue<Integer> q=new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        int n=q.size();
        int k=3;
        for(int i=0;i<n-k;i++)
        {
            q.add(q.peek());
            q.remove();
        }
        int product=1;
        for(int i=n-k;i<n;i++)
        {
           product=product * q.peek();
           q.add(q.peek());
           q.remove();
        }
        System.out.println(product);
        while(!q.isEmpty())
        {
            System.out.println(q.remove());
        }
    }
    
}
