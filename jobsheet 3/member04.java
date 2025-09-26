public class member04 {
    private String idCardNumber;
    private String name;
    private int limitLoan;
    private int loanAmount;

    public member04(String idCardNumber, String name, int limitLoan) {
        this.idCardNumber = idCardNumber;
        this.name = name;
        this.limitLoan = limitLoan;
        this.loanAmount = 0;
    }

    public String getName() {
        return name;
    }

    public int getlimitLoan() {
        return limitLoan;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public void borrow(int amount) {
        if (loanAmount + amount > limitLoan) {
            System.out.println("Loan failed!!! Amount exceeded limit.");
        } else {
            loanAmount += amount;
            System.out.println("successful loan of Rp." + amount);
        }
    }

    // public void installment(int amount) {
    //     if (amount > loanAmount) {
    //         System.out.println("Payment failed!!! Installment amount exceeds loan limit");
    //     } else {
    //         loanAmount -= amount;
    //         System.out.println("Successful payment of Rp." + amount);
    //     }
    // }

    //modif 2
    public void installment(int amount) {
        if (loanAmount == 0) {
            System.out.println("There are no loans to pay.");
            return;
        }

        int minInstallment = (int)(loanAmount * 0.1); 

        if (amount < minInstallment) {
            System.out.println("Sorry, installments must be 10% of the loan amount (" + minInstallment + ").");
        } else if (amount > loanAmount) {
            loanAmount = 0;
            System.out.println("Paying installments " + amount);
        } else {
            loanAmount -= amount;
            System.out.println("Paying installments " + amount);
        }
    }
}
