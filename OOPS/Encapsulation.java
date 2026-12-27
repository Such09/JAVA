// Encapsulation

package OOPS;

class BankAcc {
    private double balance = 0;

    // getter method
    public double getBalance() {
        return balance;
    }

    // setter method 
    public void setBalance(double amount) {
        if (amount > 0) 
            balance = balance + amount;
        else
            IO.println("Invalid amount.");
    }
}

class Encapsulation {
    public static void main(String[] args) {
        BankAcc a1 = new BankAcc();
        BankAcc a2 = new BankAcc();

        a1.setBalance(55);

        IO.println("account 1: " + a1.getBalance());
        IO.println("account 2: " + a2.getBalance());
    }
}