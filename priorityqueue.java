import java.util.*;
public class priorityqueue {
    static class student implements Comparable<student>
    {
        String name;
        int rank;
        public student(String name,int rank)
        {
            this.name=name;
            this.rank=rank;
        }
        @Override
        public int compareTo(student s)
        {
            return this.rank-s.rank;
        }
    }
    public static void main(String args[])
    {
        PriorityQueue<student> pq=new PriorityQueue<>();
        pq.add(new student("A",2));
        pq.add(new student("B",1));
        pq.add(new student("C",23));
        pq.add(new student("D",5));
        while(!pq.isEmpty())
        {
            System.out.println(pq.peek().name+ + pq.peek().rank);
            pq.remove();
        }


    }
    
}
