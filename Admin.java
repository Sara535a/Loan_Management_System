import java.util.*;
class Admin {
    private String adminId;
    private String name;
    private String password;
    private List<LoanApplication>applications;
    private List<LoanAccount>loanAccounts;
    private List<Customer>customers;

    public Admin(String adminId,String name,String password,List<LoanApplication>applications,List<LoanAccount>loanAccounts,List<Customer>customers){
        this.adminId=adminId;
        this.name=name;
        this.password=password;
        this.applications=applications;
        this.loanAccounts=loanAccounts;
        this.customers=customers;
    }

    public String getAdminId(){
        return adminId;
    }
    public void setAdminId(String adminId){
        this.adminId=adminId;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean authenticate(String adminId,String password){
        return this.adminId.equals(adminId)&&this.password.equals(password);
    }

    public List<LoanApplication>listPendingApplications(){
        List<LoanApplication>result=new ArrayList<>();
        for(LoanApplication app:applications){
            if(app.getStatus()==AppStatus.PENDING){
                result.add(app);
            }
        }
        return result;
    }

    public LoanApplication reviewApplication(String appId){
        
        for(LoanApplication app:applications){
            if(app.getApplicationId().equals(appId)){
                return app  ;
            }
        }
        return null;
    }

    public LoanAccount approveApplication(String appId,double interestRate,int tenureMonths){
        for(LoanApplication app:applications){
            if(app.getApplicationId().equals(appId)&&app.getStatus()==AppStatus.PENDING){
                Customer customer=getCustomerDetails(app.getCustomerId());
                if(customer==null){
                    app.reject("Customer record missing");
                    return null;
                }
                if(customer.getCreditScore()<700){
                    app.reject("Credit score below minimum");
                    return null;
                }
                if(app.getCollateralValue()<app.getRequestedAmount()){
                    app.reject("Collateral value insufficient");
                    return null;
                }
                if(app.getAnnualIncome()<app.getRequestedAmount()*0.5){
                    app.reject("Annual income does not support loan");
                    return null;
                }
                app.approve();
                LoanAccount acc=new LoanAccount(UUID.randomUUID().toString(),app.getApplicationId(),app.getCustomerId(),app.getRequestedAmount(),interestRate,tenureMonths);
                loanAccounts.add(acc);
                customer.addLoanAccount(acc);
                return acc;
            }
        }
        return null;
    }

    public void rejectApplication(String appId,String reason){
        for(LoanApplication app:applications){
            if(app.getApplicationId().equals(appId)&&app.getStatus()==AppStatus.PENDING){
                app.reject(reason);
                return;
            }
        }
    }

    public List<LoanAccount>listAllLoanAccounts(){
        return loanAccounts;
    }

    public List<Customer>listAllCustomers(){
        return customers;
    }

    public Customer getCustomerDetails(String custId){
        for(Customer c:customers){
            if(c.getUserId().equals(custId)){
                return c;
            }
        }
        return null;
    }
}
