package md.ion.androidapp;

public class Loan {
    public long id;
    public String borrower;
    public double amount;
    public double interestRate;
    public int months;
    public String startDate;
    public String type;
    public String status;

    public Loan(long id, String borrower, double amount, double interestRate, int months,
                String startDate, String type, String status) {
        this.id = id;
        this.borrower = borrower;
        this.amount = amount;
        this.interestRate = interestRate;
        this.months = months;
        this.startDate = startDate;
        this.type = type;
        this.status = status;
    }

    public double monthlyPayment() {
        double monthlyRate = interestRate / 100.0 / 12.0;
        if (months <= 0) return 0;
        if (monthlyRate == 0) return amount / months;
        double factor = Math.pow(1 + monthlyRate, months);
        return amount * monthlyRate * factor / (factor - 1);
    }

    public double totalInterest() {
        return monthlyPayment() * months - amount;
    }
}
