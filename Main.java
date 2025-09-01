import java.util.Scanner;

public class Main {
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);
       
       try{
        System.out.print("Enter Card NUmber: ");
        String cardNumber = scanner.nextLine();

        System.out.print("Enter Transcation Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Current Balance: ");
        double balance = Double.parseDouble(scanner.nextLine());

        Transaction tx = new Transaction(cardNumber,amount, balance);

        LoggerUtil.Log("Received transaction request - Card" + cardNumber + " , Amount: " + amount + " , Balance: "+ balance);

        String result = TransactionProcessor.processTransaction(tx);

        LoggerUtil.Log("Transcation result: "+ result);
       }
       catch(NumberFormatException e){
        LoggerUtil.Log("Error: Invalid number format");
       }
       catch(Exception e){
        LoggerUtil.Log("Error: Unexpexted error - " + e.getMessage());
       }
       finally{
        scanner.close();
       }
    }
}
