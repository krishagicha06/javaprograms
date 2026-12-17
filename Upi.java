class Payment {
    String sender;
    String receiver;
    double amount;
    String status;

    Payment(String sender, String receiver, double amount, String status) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.status = status;
    }


    Payment(String sender, String receiver)
	{
        this.sender = sender;
        this.receiver = receiver;
        this.amount = 0;
        this.status = "Pending";
    }

    public void makePayment(double amt)
	{
        this.amount = amt;
        this.status = "Paid";
    }

    public void printReceipt() {
        System.out.println("Sender: " + sender);
        System.out.println("Receiver: " + receiver);
        System.out.println("Amount: " + amount);
        System.out.println("Status: " + status);
    }
}

public class Upi {
    public static void main(String[] args) {
        Payment p1 = new Payment("Krish", "Ravi"); 
        p1.printReceipt();

        p1.makePayment(500.0); 
        System.out.println();
        p1.printReceipt();
    }
}