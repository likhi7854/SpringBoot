import  java.util.Scanner;
public  class Main{
    public static void main(String[] args) {
         ATM a = new ATM();
         a.StartAtm();
    }
}
class  ATM{
    Scanner sc = new Scanner(System.in);
     int pin = 1234;
     float Amount ;
     int attempts = 3;
     public void  StartAtm(){
            System.out.println("Enter the pin: ");
            int  EnteredPin = sc.nextInt();
            while(attempts>0) {
                if (pin != EnteredPin) {
                    attempts--;
                    System.out.println("Invalid pin: ");
                    System.out.println("Attemps left: "+attempts);
                }
                else {
                    System.out.println("Pin verified successfully");
                    DisplayMenu();
                    return;
                }
            }
         System.out.println("Too Many Attemps! try later");
    }
    public  void  DisplayMenu() {
        System.out.println("1.Check Balance ");
        System.out.println("2.Deposit Money ");
        System.out.println("3.withDrawMoney ");
        System.out.println("4.Change Pin ");
        System.out.println("5.Transaction History");
        System.out.println("6.Exit");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                checkBalance();
                break;
            case 2:
                DepositMoney();
                break;
            case 3:
                withdrawMoney();
                break;
            case 4:
                changePin();
                break;
            case 5:
                transactionHistery();
                break;
            case 6:
                exit();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
    public void checkBalance() {
        System.out.println("Balance Amount:  ₹"+Amount);
        DisplayMenu();
    }
    public void DepositMoney(){
        System.out.println("Enter the Deposit Money");
        float deposit = sc.nextFloat();
        Amount = deposit+Amount;
        System.out.println("Deposit Successfully");
        System.out.println("New balance:  ₹"+Amount);
        DisplayMenu();
    }
    public  void withdrawMoney(){
        System.out.println("Enter the withdrawMoney");
          float withDraw= sc.nextFloat();
          if(withDraw>Amount){
              System.out.println("Insufficient Balance ");
          }
          else{
              Amount = Amount-withDraw;
              System.out.println("Succesfully Money withDrawed");
              System.out.println("New Balance:  ₹"+Amount);
              DisplayMenu();
          }
    }
    public void  changePin(){
//        System.out.println("Enter the old Pin: ");
//        int oldPin = sc.nextInt();
//        if(oldPin==pin){
//            System.out.println("Enter the new Pin: ");
//            String newPin = sc.next();
//            int length = 4;
//            if( length<=newPin.length()){
//
//            }
//        }
    }
    public void  transactionHistery(){

    }
    public void exit(){
            DisplayMenu();
    }

}
