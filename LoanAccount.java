import java.time.*;
import java.time.temporal.ChronoUnit;
class LoanAccount {
    private String accountId;
    private String applicationId;
    private String customerId;
    private Double principalAmount;
    private Double principalBalance;
    private Double interestRate;
    private Integer tenureMonths;
    private Double emiAmount;
    private Integer emiDueDay = 2;
    private LocalDate startDate;
    private LocalDate nextEmiDate;
    private Boolean isActive;

    public LoanAccount() {}

    public LoanAccount(String accountId, String applicationId, String customerId, Double principalAmount, Double interestRate, Integer tenureMonths) {
        this.accountId = accountId;
        this.applicationId = applicationId;
        this.customerId = customerId;
        this.principalAmount = principalAmount;
        this.principalBalance = principalAmount;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.emiAmount = calculateEMI();
        this.startDate = LocalDate.now();
        this.nextEmiDate = computeNextDueDate(startDate);
        this.isActive = true;
    }

    private LocalDate computeNextDueDate(LocalDate referenceDate) {
        LocalDate nextMonth = referenceDate.plusMonths(1);
        int day = Math.min(emiDueDay, nextMonth.lengthOfMonth());
        return LocalDate.of(nextMonth.getYear(), nextMonth.getMonth(), day);
    }

    public String getAccountId() {
        return accountId;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Double getPrincipalAmount() {
        return principalAmount;
    }

    public Double getPrincipalBalance() {
        return principalBalance;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public Double getEmiAmount() {
        return emiAmount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getNextEmiDate() {
        return nextEmiDate;
    }

    public Boolean isActive() {
        return isActive;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setPrincipalAmount(Double principalAmount) {
        this.principalAmount = principalAmount;
    }

    public void setPrincipalBalance(Double principalBalance) {
        this.principalBalance = principalBalance;
    }
    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }
    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }
    public void setActive(Boolean active) {
        isActive = active;
    }
    public Double getMonthlyInterest() {
        return principalBalance * (interestRate / 100) / 12;
    }
    public Double getTotalLoanBalance() {
        return principalBalance + getMonthlyInterest();
    }
    public Double calculateEMI() {
        double r = interestRate / (12 * 100);
        int n = tenureMonths;
        double p = principalAmount;
        if (r==0) {
            return p / n;
        }
        return (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
    }
    public void applyPayment(Payment payment) {
        double principalComponent = 0.0;
        double interestComponent = 0.0;

        if (payment.getType() == PaymentType.EMI) {
            interestComponent = getMonthlyInterest();
            principalComponent = Math.max(0.0, payment.getAmount() - interestComponent);
        } else {
            interestComponent = 0.0;
            principalComponent = Math.min(payment.getAmount(), principalBalance);
        }

        principalBalance -= principalComponent;
        if (principalBalance < 0) {
            principalBalance = 0.0;
        }

        payment.setPrincipalPaid(principalComponent);
        payment.setInterestPaid(interestComponent);
        nextEmiDate = computeNextDueDate(nextEmiDate);

        if (principalBalance == 0.0) {
            isActive = false;
        }
    }

    public Boolean isEmiDue() {
        return LocalDate.now().isAfter(nextEmiDate) || LocalDate.now().isEqual(nextEmiDate);
    }

    public Integer getDaysLate() {
        if (LocalDate.now().isAfter(nextEmiDate)) {
            return (int) ChronoUnit.DAYS.between(nextEmiDate, LocalDate.now());
        }
        return 0;
    }
}
