package entities;

public class CorporateEntity extends Person{
    private Integer employeeAmount;

    public CorporateEntity() {
    }

    public CorporateEntity(String name, Double annualIncome, Integer employeeAmount) {
        super(name, annualIncome);
        this.employeeAmount = employeeAmount;
    }

    public Integer getEmployeeAmount() {
        return employeeAmount;
    }

    public void setEmployeeAmount(Integer employeeAmount) {
        this.employeeAmount = employeeAmount;
    }

    @Override
    public Double taxPayment() {
        if (this.employeeAmount < 10) {
            return this.annualIncome / 100 * 16;
        }
        return this.annualIncome / 100 * 14;
    }
}
