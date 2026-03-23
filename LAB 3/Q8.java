import java.util.*;
public class Q8 {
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
    static abstract class Course{
        protected String Cname;
        protected String Ccode;
        protected int credit;
        abstract void  setCname(String  Cname);
        abstract void  setCcode(String Ccode);
        abstract void  setCredit(int credit);
        abstract String  getCname();
        abstract String  getCcode();
        abstract int getCredit();
    }
   static   class UGstudent extends  Course{
       
    void  setCname(String  Cname){
        super.Cname=Cname;
    }
     void  setCcode(String Ccode){
        super.Ccode=Ccode;
     }
        void  setCredit(int credit){
            super.credit=credit;
        }
         String  getCname(){
            return super.Cname;
         }
         String  getCcode(){
            return Ccode;
         }
         int getCredit(){
            return super.credit;
         }
       
    }
   
     //static class PGstudent extends  Course{

   // }

    // class PHdstudent extends student{

    // }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.next();
        UGstudent ug=new UGstudent();

        ug.setCname("JAVA");
        ug.setCcode("UG-3456");
        ug.setCredit(4);
        System.out.println(ug.getCname()+" "+ug.getCcode()+" "+ug.getCredit());
       sc.close();
    }
    
}
