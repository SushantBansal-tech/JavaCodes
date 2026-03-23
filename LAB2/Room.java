
//package LAB2;
import java.util.*;
public class Room {
    static class room{
        int roomno;
        String roomtype;
        int roomarea;
        boolean ACmachine;
        public void setdata()
        {
            Scanner sc=new Scanner(System.in);
            roomno=sc.nextInt();
            roomtype=sc.next();
            roomarea=sc.nextInt();
            ACmachine=sc.nextBoolean();
            sc.close();
        }
        public void displaydata()
        {
          System.out.println("Room numbers are :"+roomno);
          System.out.println("Roomtype is :"+roomtype);
          System.out.println("Room area are :"+roomarea);
          System.out.println("AC MAchines are :"+ACmachine);

        }
    
    }
    public static void main(String args[])
    {
         room R=new room();
         R.setdata();
         R.displaydata();
    }
    
}
