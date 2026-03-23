import java.util.*;
public class cheapestflight {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s,int d,int w)
        {
            this.src=s;
            this.dest=d;
            this.wt=w;
        }
    }
    static class info{
        int v;
        int cost;
        int stops;
        public info(int v,int c,int s)
        {
            this.v=v;
            this.cost=c;
            this.stops=s;
        }
    }
    public static void creategraph(ArrayList<Edge> graph[],int flight[][])
    {
        for(int i=0;i<graph.length;i++)
        {
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<flight.length;i++)
        {
            int s=flight[i][0];
            int d=flight[i][1];
            int wt=flight[i][2];
            Edge e=new Edge(s,d,wt);
            graph[s].add(e);
        }
    }
    public static int minstopsflight(int n,int flight[][],int src,int dest,int k)
    {
        ArrayList<Edge> graph[]=new ArrayList[n];
        creategraph(graph,flight);
        int dist[]=new int[n];
        for(int i=0;i<n;i++)
        {
            if(i!=src)
            dist[i]=Integer.MAX_VALUE;
        }
        Queue<info> q=new ArrayDeque<>();
        q.add(new info(0,0,0));
        while(!q.isEmpty())
        {
          info curr=q.remove();
          if(curr.stops>k)
          break;

          for(int i=0;i<graph[curr.v].size();i++)
          {
            Edge e=graph[curr.v].get(i);
            int u=e.src;
            int v=e.dest;
            int w=e.wt;
            if(dist[u]!=Integer.MAX_VALUE && curr.cost+w<dist[v] && curr.stops<=k)
            {
                dist[v]=curr.cost+w;
                q.add(new info(v,dist[v],curr.stops+1));
            }

          }
          
        }
        if(dist[dest]==Integer.MAX_VALUE)
        return -1;
        else 
        return dist[dest];
    }
    public static void main(String args[])
    {
        int n=4;
        int flight[][]={{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        int src=0,dist=3,k=1;
        int ans=minstopsflight(n,flight,src,dist,k);
        System.out.println(ans);
    }


    
}
