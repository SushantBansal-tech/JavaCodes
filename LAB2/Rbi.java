//package LAB2;

public class Rbi {
    interface RBI {
        void setInterest(double interest);
    }
    
    static class Bank implements RBI {
        double interest;
    
        @Override
        public void setInterest(double interest) {
            this.interest = interest;
        }
    }
    
   static class SBI implements RBI {
        @Override
        public void setInterest(double interest) {
            System.out.println("SBI Interest Rate Set: " + interest);
        }
    }
    
   static  class ICICI implements RBI {
        @Override
        public void setInterest(double interest) {
            System.out.println("ICICI Interest Rate Set: " + interest);
        }
    }
    
   static  class HDFC implements RBI {
        @Override
        public void setInterest(double interest) {
            System.out.println("HDFC Interest Rate Set: " + interest);
        }
    }
    
   
        public static void main(String[] args) {
            RBI rbi;
    
            rbi = new SBI();
            rbi.setInterest(5.0);
    
            rbi = new ICICI();
            rbi.setInterest(6.0);
    
            rbi = new HDFC();
            rbi.setInterest(7.0);
    
            Bank bank = new Bank();
            bank.setInterest(8.0);
    
            SBI sbi = new SBI();
            sbi.setInterest(9.0);
    
            ICICI icici = new ICICI();
            icici.setInterest(10.0);
    
            HDFC hdfc = new HDFC();
            hdfc.setInterest(11.0);
        }
    }
    
    
    
    

