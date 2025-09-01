import java.util.UUID;

public class TransactionProcessor {
    
    public static String processTransaction(Transaction tx){

        if(tx.getAmount() <= 0){
            return "ERROR: Invalid amount";
        }

        if(tx.getCardNumber() == null || tx.getCardNumber() == null || tx.getCardNumber().length() < 12){
           return "ERROR: Invalid card number";
        }

        if(tx.getBalance() >= tx.getAmount()){
            tx.setBalance(tx.getBalance() - tx.getAmount());
            return "APPROVED - Transaction ID:" + UUID.randomUUID();
        }
        else{
            return "DECLINE - Insufficient balance";
        }
    }
}
