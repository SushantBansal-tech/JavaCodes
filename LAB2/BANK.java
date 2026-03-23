//package LAB2;

public class BANK {
    static class Bank {
        double interest;
    
        void setInterest(double interest) {
            this.interest = interest;
        }
    }
    
    static class SBI extends Bank {
        void setInterest(double interest) {
            this.interest = interest;
            System.out.println("SBI Interest Rate Set: " + interest);
        }
    }
    
    static class ICICI extends Bank {
        void setInterest(double interest) {
            this.interest = interest;
            System.out.println("ICICI Interest Rate Set: " + interest);
        }
    }
    
    static class HDFC extends Bank {
        void setInterest(double interest) {
            this.interest = interest;
            System.out.println("HDFC Interest Rate Set: " + interest);
        }
    }
    
    
        public static void main(String[] args) {
            Bank bank;
    
            bank = new SBI();
            bank.setInterest(5.0);
    
            
            bank = new ICICI();
            bank.setInterest(6.0);
    
            
            bank = new HDFC();
            bank.setInterest(7.0);
    
           
            if (bank instanceof SBI) {
                ((SBI) bank).setInterest(8.0);
            }
    
          
            if (bank instanceof ICICI) {
                ((ICICI) bank).setInterest(9.0);
            }
    
            
            if (bank instanceof HDFC) {
                ((HDFC) bank).setInterest(10.0);
            }
        }
    }
    
    

