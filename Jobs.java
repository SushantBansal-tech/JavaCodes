import java.util.*;
public class Jobs {
    static class JOB{
        int deadline;
        int profit;
        int id;
        public JOB(int i,int d,int p)
        {
            deadline=d;
            profit=p;
            id=i;
        }
    }
    public static void main(String args[])
    {
        int jobinfo[][]={{2,300},{5,200},{3,190},{3,180},{4,120},{2,100}};
        ArrayList<JOB> job=new ArrayList<>();
        for(int i=0;i<jobinfo.length;i++)
        {
            job.add(new JOB(i,jobinfo[i][0],jobinfo[i][1]));
        }
        Collections.sort(job,(obj1,obj2)->obj2.profit-obj1.profit);
        int time=0;
        ArrayList<Integer> seq=new ArrayList<>();
        for(int i=0;i<job.size();i++)
        {
            JOB curr=job.get(i);
            if(curr.deadline>time)
            {
                seq.add(curr.profit);
                time++;
            }
        }
        
        for(int i=0;i<seq.size();i++){
            System.out.println(seq.get(i));
        }
        
    }
    
}
