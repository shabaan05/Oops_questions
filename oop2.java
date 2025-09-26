public class oop2 {
    public class BankAcooount{
      private  double balance;
       private double AccountNum;
        BankAcooount( double balance, double AccountNum){
            this.AccountNum = AccountNum;
            this.balance = balance;
        }
        public double getAccount(){
            return AccountNum;
        }

        public void setAccount(double AccountNum){
            this.AccountNum = AccountNum;
        }
        public double getbalance(){
            return balance;
        }

        public void setbalance(double balance){
            this.balance = balance;
        }
        // public void displayDetails(){   // one of way
        //     System.out.println("details are"+ balance+" acc numbe is"+ AccountNum);
        // }
    }
        public static void main(String[] args) {
oop2 outer = new oop2();
oop2.BankAcooount b1 = outer.new BankAcooount(20000, 12345);
b1.setbalance(20000);    
b1.setAccount(12345);
System.out.println("balance is "+ b1.getbalance()+ " acc num is"+ b1.getAccount());

    }

    }
    

