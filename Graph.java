import java.util.*;
public class Graph {
    static class Edge
    {
        int src;
        int dist;
        int wt;
        public Edge(int s,int d,int w)
        {
            this.src=s;
            this.dist=d;
            this.wt=w;
        }
    }
    public static void bst(ArrayList<Edge> graph[])
    {
        Queue<Integer> q=new ArrayDeque<>();
        boolean visit[]=new boolean[graph.length];
        q.add(graph[0].get(0).src);
       /// visit[graph[0].get(0).src]=true;
        while(!q.isEmpty())
        {
            int curr=q.remove();
            if(!visit[curr])
            {
                System.out.print(curr+" ");
                visit[curr]=true;
                for(int i=0;i<graph[curr].size();i++)
                {
                    Edge e=graph[curr].get(i);
                    q.add(e.dist);
                }
            }
        }
    }
    public static boolean haspath(ArrayList<Edge> graph[],int src,int dist,boolean visit[])
    {
       if(src== dist)
      { return true;}

       visit[src]=true;

       for(int i=0;i<graph[src].size();i++)
       {
           Edge e=graph[src].get(i);
           if(!visit[e.dist] && haspath(graph,e.dist,dist,visit))
           return true;
       }
       return false;
    }

    public static void dfs(ArrayList<Edge> graph[],boolean visit[],int curr)
    {
        
        System.out.print(curr+" ");
        visit[curr]=true;

        for(int i=0;i<graph[curr].size();i++)
        {
            Edge e=graph[curr].get(i);
            if(!visit[e.dist])
            {
                dfs(graph,visit,e.dist);
            }
        }
    }
    public static boolean detectcycle(ArrayList<Edge> graph[])
    {
        boolean visit[]=new boolean[graph.length];
       for(int i=0;i<graph.length;i++)
       {
        if(!visit[i])
        {
            if(detectcycleutil(graph,visit,i,-1))
            return true;
        }
       }
          return false;
    }

    public static boolean detectcycleutil(ArrayList<Edge> graph[],boolean visit[],int curr,int par)
    {
          visit[curr]=true;
          for(int i=0;i<graph[curr].size();i++)
          {
            Edge e=graph[curr].get(i);
            if(!visit[e.dist])//case 3
            {
                if(detectcycleutil(graph,visit,e.dist,curr));
                return true;
            }
            else if(visit[e.dist] && e.dist!=curr)// case 1
           { return true;}
           //case 2 do nothing just continue;
          }
          return false;
    }
    public static boolean bipartitegraph(ArrayList<Edge> graph[])
    {
        Queue<Integer> q=new ArrayDeque<>();
        int visit[]=new int[graph.length];
        for(int i=0;i<graph.length;i++)
        {
            visit[i]=-1;
        }
        for(int i=0;i<graph.length;i++)
        {
            q.add(i);
            visit[i]=0;//Yellow AND 1(Blue)
            while(!q.isEmpty())
            {
                int curr=q.remove();
                for(int j=0;j<graph[curr].size();j++)
                {
                    Edge e=graph[curr].get(j);
                    if(visit[e.dist]==-1)
                    {
                        int newcolor=visit[curr]==0?1:0;
                        visit[e.dist]=newcolor;
                        q.add(e.dist);
                    }
                    else
                    {
                        if(visit[e.dist]==visit[curr])
                        return false;
                    }
                }
            }
        }
        return true;
    }
    public static boolean isCycle(ArrayList<Edge> graph[])//dfs
    {
        boolean visit[]=new boolean[graph.length];
        boolean stack[]=new boolean[graph.length];

        for(int i=0;i<graph.length;i++)
        {
            if(!visit[i])
            {
                if(isCycleUtil(graph,visit,stack,i))
                return true;
            }
        }
       return false;
    }
    public static boolean isCycleUtil(ArrayList<Edge> graph[],boolean visit[],boolean stack[],int curr)
    {
        visit[curr]=true;
        stack[curr]=true;

        for(int i=0;i<graph[curr].size();i++)
        {
            Edge e=graph[curr].get(i);
            if(stack[e.dist])
            return true;

           else if(!visit[e.dist] && isCycleUtil(graph,visit,stack,e.dist))
            return true;

        }
        stack[curr]=false;
        return false;
    }
    public static void topsort(ArrayList<Edge> graph[])
    {
        boolean visit[]=new boolean[graph.length];
        Stack<Integer> s=new Stack<>();

        for(int i=0;i<graph.length;i++)
        {
            if(!visit[i])
            topsortUtil(graph,visit,s,i);
        }

        while(!s.isEmpty())
        {
            System.out.print(s.pop()+" ");
        }
    }
    public static void topsortUtil(ArrayList<Edge> graph[],boolean visit[],Stack<Integer> s,int curr)
    {
        visit[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
           Edge e=graph[curr].get(i);
           if(!visit[e.dist])
           topsortUtil(graph,visit,s,e.dist);
        }

        s.add(curr);
    }
    public static void callindegree(ArrayList<Edge> graph[],int indegree[])
    {
        for(int i=0;i<graph.length;i++)
        {
            for(int j=0;j<graph[i].size();j++)
            {
                Edge e=graph[i].get(j);
                indegree[e.dist]++;
            }
        }
    }
    public static void topsortbfs(ArrayList<Edge> graph[])
    {
        int indegree[]=new int[graph.length];
        callindegree(graph,indegree);
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<indegree.length;i++)
        {
            if(indegree[i]==0)
            q.add(i);
        }
        while(!q.isEmpty())
        {
            int curr=q.remove();
            System.out.print(curr+" ");
            for(int i=0;i<graph[curr].size();i++)
            {
                Edge e=graph[curr].get(i);
                indegree[e.dist]--;
                if(indegree[e.dist]==0)
                q.add(e.dist);
            }
        }
    }
    static class Pair implements Comparable<Pair>
    {
        int n;
        int path;
        public Pair(int n,int path)
        {
            this.n=n;
            this.path=path;
        }
        @Override
        public int compareTo(Pair p2)
        {
            return this.path-p2.path;
        }
    }
    public static void dijkastra(ArrayList<Edge> graph[],int src)
    {
        boolean visit[]=new boolean[graph.length];
        int dist[]=new int[graph.length];
        for(int i=0;i<graph.length;i++)
        {
            if(i!=src)
            {
                dist[i]=Integer.MAX_VALUE;
            }
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        pq.add(new Pair(src,0));
        while(!pq.isEmpty())
        {
            Pair curr=pq.remove();
            int node=curr.n;
            if(!visit[node])
            {
                visit[node]=true;
                for(int i=0;i<graph[node].size();i++)
                {
                    Edge e=graph[node].get(i);
                    int u=e.src;
                    int v=e.dist;
                    int wt=e.wt;
                    if(dist[u]+wt<dist[v])               
                  {
                 dist[v]=dist[u]+wt;
                 pq.add(new Pair(v,dist[v]));
                  }
                }  
            }
        }

    }
    public static void bellmanfordalgo(ArrayList<Edge> graph[],int src){
        int dist[]=new int[graph.length];
        for(int i=0;i<graph.length;i++)
        {
            if(i!=src)
            dist[i]=Integer.MAX_VALUE;
        }
        for(int i=0;i<graph.length;i++)
        {
            for(int j=0;j<graph.length;j++)
            {
                for(int k=0;k<graph[j].size();k++)
                {
                    Edge e=graph[j].get(k);

                    int s=e.src;
                    int d=e.dist;
                    int wt=e.wt;
                    if(dist[s]!=Integer.MAX_VALUE && dist[s]+wt<dist[d])
                    {
                        dist[d]=dist[s]+wt;
                    }

                }
            }
        }
        for(Integer ans:dist)
        {
            System.out.println(ans);
        }
    }

    public static void main(String args[])
    {
        int V=6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph=new ArrayList[V];
        for(int i=0;i<V;i++)
        {
            graph[i]=new ArrayList<>();
        }

        //graph[0].add(new Edge(0,1,5));
       // graph[0].add(new Edge(0,2,5));

        // graph[1].add(new Edge(1,0,5));
        // graph[1].add(new Edge(1,2,1));
      //  graph[1].add(new Edge(1,3,3));

       // graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,1));
       // graph[2].add(new Edge(2,4,2));

         graph[3].add(new Edge(3,1,3));
        // graph[3].add(new Edge(3,2,1));

        // graph[4].add(new Edge(4,2,2));
        graph[4].add(new Edge(4,0,2));
        graph[4].add(new Edge(4,1,2));

        graph[5].add(new Edge(5,0,2));
        graph[5].add(new Edge(5,2,2));

        // bst(graph);
        // System.out.println();
        //dfs(graph,new boolean[graph.length],graph[0].get(0).src);
    //    boolean ans= haspath(graph,0,4,new boolean[graph.length]);
    //    System.out.println(ans);
    // System.out.println(detectcycle(graph));
    // System.out.println(bipartitegraph(graph));
   // System.out.println(isCycle(graph));
   topsort(graph);
   System.out.println();
   topsortbfs(graph);
           

    }
    
}
