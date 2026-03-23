import java.util.*;
public class Mininumtime {
    public static void main(String args[])
    {
        int time=0;
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int k=sc.nextInt();
        int arr[]=new int[k];
        for(int i=0;i<k;i++)
        {
               arr[i]=sc.nextInt();
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());
        for(int i=0;i<k;i++)
        {
            int n=arr[i];
            if(i-1>=0 && n-1!=arr[i-1] && n-1<=N)
            {
                if(pq.size()>0)
                {
                    if(pq.peek()!=n-1)
                    pq.add(n-1);
                }
                else
                {
                    pq.add(n-1);
                }
            }
            else
            if(n-1<=N)
            pq.add(n-1);
            if(i+1<k && n+1!=arr[i+1] && n+1<=N)
            {
                if(pq.size()>0)
                {
                    if(pq.peek()!=n+1)
                    pq.add(n+1);
                }
                else
                {
                    pq.add(n+1);
                }
            }
            else
            if(n+1<=N)
            pq.add(n+1);
            pq.add(n);
        }
        time++;
        if(pq.size()!=N)
        {
            
        }
    }
    
}
