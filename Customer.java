import java.util.*;

class Customer extends User {
    private double annualIncome;
    private int creditScore=700;
    private String phone;
    private String address;
    private List<LoanApplication>applications=new ArrayList<>();
    private List<LoanAccount>loanAccounts=new ArrayList<>();
    private List<Payment>payments=new ArrayList<>();

    public Customer(String userId,String name,String email,String password,double annualIncome,String phone,String address){
        super(userId,name,email,password,Role.CUSTOMER);
        this.annualIncome=annualIncome;
        this.phone=phone;
        this.address=address;
    }

    public double getAnnualIncome(){
        return annualIncome;
    }
    public void setAnnualIncome(double annualIncome){
        this.annualIncome=annualIncome;
    }

    public int getCreditScore(){
        return creditScore;
    }
    public void setCreditScore(int creditScore){
        this.creditScore=creditScore;
    }

    public String getPhone(){
        return phone;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }

    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address=address;
    }

    public void register(){
        System.out.println("Customer registered successfully");
    }

    public LoanApplication applyLoan(String appId,double amount,String collateralInfo,double collateralValue){
        LoanApplication app=new LoanApplication(appId,this.getUserId(),amount,this.annualIncome,collateralInfo,collateralValue);
        applications.add(app);
        return app;
    }

    public Payment payEMI(String accountId,double amount){
        for(LoanAccount acc:loanAccounts){
            if(acc.getAccountId().equals(accountId)){
                Payment p=new Payment(UUID.randomUUID().toString(),accountId,this.getUserId(),amount,PaymentType.EMI,acc.getNextEmiDate());
                acc.applyPayment(p);
                payments.add(p);
                return p;
            }
        }
        return null;
    }

    public Payment payPrincipal(String accountId,double amount){
        for(LoanAccount acc:loanAccounts){
            if(acc.getAccountId().equals(accountId)){
                Payment p=new Payment(UUID.randomUUID().toString(),accountId,this.getUserId(),amount,PaymentType.PRINCIPAL_PREPAYMENT,acc.getNextEmiDate());
                acc.applyPayment(p);
                payments.add(p);
                return p;
            }
        }
        return null;
    }

    public double checkBalance(String accountId){
        for(LoanAccount acc:loanAccounts){
            if(acc.getAccountId().equals(accountId)){
                return acc.getTotalLoanBalance();
            }
        }
        return 0;
    }

    public AppStatus getApplicationStatus(String appId){
        for(LoanApplication app:applications){
            if(app.getApplicationId().equals(appId)){
                return app.getStatus();
            }
        }
        return null;
    }

    public List<Payment>getPaymentHistory(String accountId){
        List<Payment>result=new ArrayList<>();
        for(Payment p:payments){
            if(p.getAccountId().equals(accountId)){
                result.add(p);
            }
        }
        return result;
    }

    public double getTotalEMIPaid(String accountId){
        double total=0;
        for(Payment p:payments){
            if(p.getAccountId().equals(accountId)&&p.getType()==PaymentType.EMI){
                total+=p.getAmount();
            }
        }
        return total;
    }

    public int updateCreditScore(int score){
        creditScore+=score;
        if(creditScore>900)creditScore=900;
        if(creditScore<300)creditScore=300;
        return creditScore;
    }

    public void addLoanAccount(LoanAccount acc){
        loanAccounts.add(acc);
    }

    public LoanAccount getLoanAccount(String accountId){
        for(LoanAccount acc:loanAccounts){
            if(acc.getAccountId().equals(accountId)){
                return acc;
            }
        }
        return null;
    }

    public List<LoanAccount>getLoanAccounts(){
        return loanAccounts;
    }

    public List<LoanApplication>getApplications(){
        return applications;
    }
}
