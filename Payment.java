import java.time.*;
import java.time.temporal.ChronoUnit;

class Payment {
    private String paymentId;
    private String accountId;
    private String customerId;
    private Double amount;
    private Double principalPaid;
    private Double interestPaid;
    private LocalDate paymentDate;
    private LocalDate dueDate;
    private Integer daysLate=0;
    private PaymentType type;
    private PaymentStatus status;
    private Integer creditDelta=0;

    public Payment(String paymentId,String accountId,String customerId,Double amount,PaymentType type,LocalDate dueDate){
        this.paymentId=paymentId;
        this.accountId=accountId;
        this.customerId=customerId;
        this.amount=amount;
        this.type=type;
        this.dueDate=dueDate;
        this.paymentDate=LocalDate.now();
        this.status=PaymentStatus.SUCCESS;

        int diff=(int)ChronoUnit.DAYS.between(dueDate,paymentDate);
        daysLate=diff>0?diff:0;
        creditDelta=computeCreditDelta();
    }

    public String getPaymentId(){
        return paymentId;
    }
    public String getAccountId(){
        return accountId;
    }
    public String getCustomerId(){
        return customerId;
    }
    public Double getAmount(){
        return amount;
    }
    public PaymentType getType(){
        return type;
    }
    public LocalDate getPaymentDate(){
        return paymentDate;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public Integer getDaysLate(){
        return daysLate;
    }
    public Integer getCreditDelta(){
        return creditDelta;
    }
    public Double getPrincipalPaid(){
        return principalPaid;
    }
    public Double getInterestPaid(){
        return interestPaid;
    }
    public PaymentStatus getStatus(){
        return status;
    }

    public void setPrincipalPaid(Double principalPaid){
        this.principalPaid=principalPaid;
    }

    public void setInterestPaid(Double interestPaid){
        this.interestPaid=interestPaid;
    }

    public String getDetails(){
        return String.format("%s | Amount: %.2f | Type: %s | Paid On: %s | Due: %s | Late Days: %d",paymentId,amount,type,paymentDate,dueDate,daysLate);
    }

    private Integer computeCreditDelta(){
        if(type!=PaymentType.EMI){
            return 0;
        }
        if(daysLate==0 && paymentDate.equals(dueDate)){
            return 10;
        }
        return -daysLate;
    }
}
