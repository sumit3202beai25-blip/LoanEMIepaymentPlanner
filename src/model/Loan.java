package model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Loan {

	private int loanId;
    private String borrowerName;
    private BigDecimal principal;
    private BigDecimal annualInterestRate;
    private int tenureMonths;
    private LocalDate startDate;
    private BigDecimal emiAmount;

    // Constructor
    public Loan(String borrowerName,
                BigDecimal principal,
                BigDecimal annualInterestRate,
                int tenureMonths,
                LocalDate startDate) {

        this.borrowerName = borrowerName;
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.tenureMonths = tenureMonths;
        this.startDate = startDate;
        this.emiAmount = BigDecimal.ZERO;
    }

    // Getters and Setters

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public BigDecimal getPrincipal() {
        return principal;
    }

    public void setPrincipal(BigDecimal principal) {
        this.principal = principal;
    }

    public BigDecimal getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(BigDecimal annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(int tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public BigDecimal getEmiAmount() {
        return emiAmount;
    }

    public void setEmiAmount(BigDecimal emiAmount) {
        this.emiAmount = emiAmount;
    }
}
