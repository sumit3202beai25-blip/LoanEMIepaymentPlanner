package model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Payment {

    private int paymentId;
    private int installmentId;
    private BigDecimal amountPaid;
    private LocalDate paymentDate; 
    public Payment(int installmentId,
            BigDecimal amountPaid,
            LocalDate paymentDate) {

 this.installmentId = installmentId;
 this.amountPaid = amountPaid;
 this.paymentDate = paymentDate;
}
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	public int getInstallmentId() {
		return installmentId;
	}
	public void setInstallmentId(int installmentId) {
		this.installmentId = installmentId;
	}
	public BigDecimal getAmountPaid() {
		return amountPaid;
	}
	public void setAmountPaid(BigDecimal amountPaid) {
		this.amountPaid = amountPaid;
	}
	public LocalDate getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(LocalDate paymentDate) {
		this.paymentDate = paymentDate;
	}
    
}
