import java.time.*;

class LoanApplication {
    private String applicationId;
    private String customerId;
    private Double requestedAmount;
    private Double annualIncome;
    private String collateralInfo;
    private Double collateralValue;
    private AppStatus status=AppStatus.PENDING;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
    private String rejectionReason;

    public LoanApplication(String applicationId,String customerId,Double requestedAmount,Double annualIncome,String collateralInfo,Double collateralValue){
        this.applicationId=applicationId;
        this.customerId=customerId;
        this.requestedAmount=requestedAmount;
        this.annualIncome=annualIncome;
        this.collateralInfo=collateralInfo;
        this.collateralValue=collateralValue;
        this.submittedAt=LocalDateTime.now();
    }

    public String getApplicationId(){
        return applicationId;
    }
    public String getCustomerId(){
        return customerId;
    }
    public Double getRequestedAmount(){
        return requestedAmount;
    }
    public AppStatus getStatus(){
        return status;
    }

    public Double getAnnualIncome(){
        return annualIncome;
    }

    public String getCollateralInfo(){
        return collateralInfo;
    }

    public Double getCollateralValue(){
        return collateralValue;
    }

    public LocalDateTime getSubmittedAt(){
        return submittedAt;
    }

    public LocalDateTime getReviewedAt(){
        return reviewedAt;
    }

    public String getRejectionReason(){
        return rejectionReason;
    }

    public void approve(){
        status=AppStatus.APPROVED;
        reviewedAt=LocalDateTime.now();
    }

    public void reject(String reason){
        status=AppStatus.REJECTED;
        rejectionReason=reason;
        reviewedAt=LocalDateTime.now();
    }
}
