package entities;

public class IndividualAccount extends Person{
    private Double healthExpenses = 0.0;

    public IndividualAccount(){
    }

    public IndividualAccount(String name, Double annualIncome, Double healthExpenses) {
        super(name, annualIncome);
        this.healthExpenses = healthExpenses;
    }

    @Override
    public Double taxPayment() {
        double tax = 0.0;
        if (this.annualIncome < 20000.00 || this.annualIncome < 20000.00 && this.healthExpenses > 0) {
            tax = (this.annualIncome / 100 * 15) - (this.healthExpenses / 100 * 50);
        }
        else if (this.annualIncome >= 20000.00) {
            tax = (this.annualIncome / 100 * 25) - (this.healthExpenses / 100 * 50);
        }
        return tax;
    }
}
