import java.util.*;
public class Q7 {
   static  abstract class student{
        protected String name;
        protected String regno;
        protected String fathername;
        protected String curraddress;
        protected String peraddress;
        protected String phno;
        protected String emailid;
        public   student(String name,String regno,String fathername,String curraddress,String peraddress,String phno,String emailid){
            this.name=name;
            this.regno=regno;
            this.fathername=fathername;
            this.curraddress=curraddress;
            this.peraddress=peraddress;
            this.phno=phno;
            this.emailid=emailid;
        }
       public void display(){
        System.out.println(name);
        System.out.println(regno);
        System.out.println(fathername);
        System.out.println(curraddress);
        System.out.println(peraddress);
        System.out.println(phno);
        System.out.println(emailid);
       }
    }
   static   class UGstudent extends  student{
       
    String qualifyingdegree;
    int marks;

    public UGstudent(String name, String regno, String fathername, String curraddress, String peraddress, String phno, String emailid, String qualifyingdegree, int marks) {
        super(name, regno, fathername, curraddress, peraddress, phno, emailid);
        this.qualifyingdegree = qualifyingdegree;
        this.marks = marks;
    }
      
        public void getdata(){
            System.out.println(qualifyingdegree);
            System.out.println(marks+"%");
        }


    }
    // class PGstudent extends  student{

    // }

    // class PHdstudent extends student{

    // }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.next();
        UGstudent ug=new UGstudent(name,"106","Vivek","Agra","Agra","12345","sushant@gmail.com","Btech",85 );
        ug.display();
        ug.getdata();
       sc.close();
    }
    
}
