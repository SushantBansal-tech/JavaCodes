import java.util.*;
public class Q9 {
    static abstract class Payment {
        protected String paymentId;
       abstract void setId(String paymentId);
       abstract String getId();
    }

    static class DD extends Payment{
     protected String Bname;
     protected String Branchname;
     protected int DDno;
     protected String DDdate;
    void setId(String paymentId){
        super.paymentId=paymentId;
     }
    String getId(){
        return super.paymentId;
     }
     void setBname(String Bname){
        this.Bname=Bname;
     }
    String getBname(){
        return Bname;
     }
     void setBranchname(String Branchname){
        this.Branchname=Branchname;
     }
    String getBranchname(){
        return Branchname;
     }
     void set(int DDno,String DDdate){
      this.DDno=DDno;
      this.DDdate=DDdate;
     }
    int  getno(){
        return DDno;
     }
     
    String  getdate(){
        return DDdate;
     }
    }

    static class UPI extends Payment{
        protected String upiid;
        void setId(String paymentId){
            super.paymentId=paymentId;
         }
        String getId(){
            return super.paymentId;
         }
         void setupiid(String id){
            this.upiid=id;
         }
         String getupiid(){
            return upiid;
         }
    }
    static class NB extends Payment{
        protected String Bname;
        protected String account;
        protected String tId;
        void setId(String paymentId){
            super.paymentId=paymentId;
        }
        String getId(){
            return super.paymentId;
        }
        void setdeatils(String Bname,String account,String tId){
            this.Bname=Bname;
            this.account=account;
            this.tId=tId;
        }

        String getBname(){
            return Bname;
        }
        String getaccount(){
            return account;
        }
        String gettid(){
            return tId;
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.next();
        DD dd=new DD();
        UPI upi=new UPI();
        NB nb=new NB();
        nb.setId("abcedfs123466");
        nb.setdeatils("HDFC","4567809142","TID12345");
        upi.setId("abcdef1234");
        upi.setupiid("123445-hdfc");
        dd.setId("abcdefg1234");
        dd.setBname("HDFC");
        dd.setBranchname("Agrahdfc");
        dd.set(12,"24-01-2004" );
        System.out.println("Demand draft details:");
        System.out.println(dd.getId()+" "+dd.getBname()+" "+dd.getBranchname()+" "+dd.getno()+" "+dd.getdate());
        System.out.println("UPI payment details:");
        System.out.println(upi.getId()+" "+upi.getupiid());
        System.out.println("Net Banking Details:");
        System.out.println(nb.getId()+" "+nb.getBname()+" "+nb.getaccount()+" "+nb.gettid());
        

    }
    
}
