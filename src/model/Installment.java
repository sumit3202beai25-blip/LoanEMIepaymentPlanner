package model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Installment {

	  private int installmentId;
	    private int loanId;
	    private int installmentNumber;

	    private BigDecimal emiAmount;
	    private BigDecimal openingBalance;
	    private BigDecimal principalComponent;
	    private BigDecimal interestComponent;
	    private BigDecimal closingBalance;

	    private LocalDate dueDate;
	    private String status;
	    
	    public Installment(int loanId,
                int installmentNumber,
                BigDecimal emiAmount,
                BigDecimal openingBalance,
                BigDecimal principalComponent,
                BigDecimal interestComponent,
                BigDecimal closingBalance,
                LocalDate dueDate) {

 this.loanId = loanId;
 this.installmentNumber = installmentNumber;
 this.emiAmount = emiAmount;
 this.openingBalance = openingBalance;
 this.principalComponent = principalComponent;
 this.interestComponent = interestComponent;
 this.closingBalance = closingBalance;
 this.dueDate = dueDate;

 this.status = "PENDING";
}

		public int getInstallmentId() {
			return installmentId;
		}

		public void setInstallmentId(int installmentId) {
			this.installmentId = installmentId;
		}

		public int getLoanId() {
			return loanId;
		}

		public void setLoanId(int loanId) {
			this.loanId = loanId;
		}

		public int getInstallmentNumber() {
			return installmentNumber;
		}

		public void setInstallmentNumber(int installmentNumber) {
			this.installmentNumber = installmentNumber;
		}

		public BigDecimal getEmiAmount() {
			return emiAmount;
		}

		public void setEmiAmount(BigDecimal emiAmount) {
			this.emiAmount = emiAmount;
		}

		public BigDecimal getOpeningBalance() {
			return openingBalance;
		}

		public void setOpeningBalance(BigDecimal openingBalance) {
			this.openingBalance = openingBalance;
		}

		public BigDecimal getPrincipalComponent() {
			return principalComponent;
		}

		public void setPrincipalComponent(BigDecimal principalComponent) {
			this.principalComponent = principalComponent;
		}

		public BigDecimal getInterestComponent() {
			return interestComponent;
		}

		public void setInterestComponent(BigDecimal interestComponent) {
			this.interestComponent = interestComponent;
		}

		public BigDecimal getClosingBalance() {
			return closingBalance;
		}

		public void setClosingBalance(BigDecimal closingBalance) {
			this.closingBalance = closingBalance;
		}

		public LocalDate getDueDate() {
			return dueDate;
		}

		public void setDueDate(LocalDate dueDate) {
			this.dueDate = dueDate;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
	    
}
