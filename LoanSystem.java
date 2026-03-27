import java.time.format.DateTimeFormatter;
import java.util.*;

class LoanSystem {
    private static final List<Customer> customers = new ArrayList<>();
    private static final List<LoanApplication> applications = new ArrayList<>();
    private static final List<LoanAccount> loanAccounts = new ArrayList<>();
    private static final List<CreditScoreLog> creditLogs = new ArrayList<>();
    private static final Admin admin = new Admin("A101","BankAdmin","admin@123",applications,loanAccounts,customers);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MMM dd, yyyy");
    private static final DateTimeFormatter LOG_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\nLoan Management System");
            System.out.println("1. Admin login");
            System.out.println("2. Customer registration");
            System.out.println("3. Customer login");
            System.out.println("0. Exit");
            System.out.print("Select option: ");
            String option=sc.nextLine();
            switch(option){
                case "1":
                    handleAdminLogin(sc);
                    break;
                case "2":
                    handleCustomerRegistration(sc);
                    break;
                case "3":
                    handleCustomerLogin(sc);
                    break;
                case "0":
                    System.out.println("Thank you for visiting.");
                    return;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private static void handleAdminLogin(Scanner sc){
        System.out.print("Enter admin ID: ");
        String adminId=sc.nextLine();
        System.out.print("Enter password: ");
        String password=sc.nextLine();
        if(!admin.authenticate(adminId,password)){
            System.out.println("Invalid credentials.");
            return;
        }
        adminMenu(sc);
    }

    private static void adminMenu(Scanner sc){
        while(true){
            System.out.println("\n Admin Menu");
            System.out.println("1. List pending applications");
            System.out.println("2. Approve application");
            System.out.println("3. Reject application");
            System.out.println("4. List loan accounts");
            System.out.println("5. List customers with balances");
            System.out.println("6. View credit score log");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String option=sc.nextLine();
            switch(option){
                case "1":
                    listPendingApplications();
                    break;
                case "2":
                    approveApplicationFlow(sc);
                    break;
                case "3":
                    rejectApplicationFlow(sc);
                    break;
                case "4":
                    listLoanAccounts();
                    break;
                case "5":
                    listCustomers();
                    break;
                case "6":
                    listCreditLogs();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private static void listPendingApplications(){
        List<LoanApplication>pending=admin.listPendingApplications();
        if(pending.isEmpty()){
            System.out.println("No pending applications.");
            return;
        }
        for(LoanApplication app:pending){
            Customer customer=admin.getCustomerDetails(app.getCustomerId());
            System.out.printf("\n AppId: " + app.getApplicationId() + "| Amount:" + app.getRequestedAmount() + "| Customer:" + customer!=null?customer.getName():app.getCustomerId() +  "| Income:" + app.getAnnualIncome(),app.getCollateralInfo() + "| Collateral:"+ app.getCollateralValue());
        }
    }

    private static void approveApplicationFlow(Scanner sc){
        System.out.print("Enter application id: ");
        String appId=sc.nextLine();
        System.out.print("Enter annual interest rate (%): ");
        double rate=Double.parseDouble(sc.nextLine());
        System.out.print("Enter Months of EMI: ");
        int approvedamount=Integer.parseInt(sc.nextLine());
        LoanAccount account=admin.approveApplication(appId,rate,approvedamount);
        if(account!=null){
            System.out.println("Application approved. Account created: "+account.getAccountId());
            return;
        }
        LoanApplication app=admin.reviewApplication(appId);
        if(app==null){
            System.out.println("Application not found.");
        }else if(app.getStatus()==AppStatus.REJECTED){
            System.out.println("Application rejected: "+app.getRejectionReason());
        }else{
            System.out.println("Application still pending or criteria missing.");
        }
    }

    private static void rejectApplicationFlow(Scanner sc){
        System.out.print("Enter application id: ");
        String appId=sc.nextLine();
        System.out.print("Enter rejection reason: ");
        String reason=sc.nextLine();
        admin.rejectApplication(appId,reason);
        System.out.println("Application rejected.");
    }

    private static void listLoanAccounts(){
        List<LoanAccount>accounts=admin.listAllLoanAccounts();
        if(accounts.isEmpty()){
            System.out.println("No loan accounts yet.");
            return;
        }
        for(LoanAccount acc:accounts){
            Customer customer=admin.getCustomerDetails(acc.getCustomerId());
            System.out.println("Account: " + acc.getAccountId() + "| Customer: " + customer!=null?customer.getName():acc.getCustomerId() + "| Principal: "+ acc.getPrincipalBalance() + "| Balance: " + acc.getTotalLoanBalance() + "| Next Due: " + acc.getNextEmiDate().format(DATE_FORMAT) + "| Active:" + acc.isActive());
        }
    }

    private static void listCustomers(){
        List<Customer>list=admin.listAllCustomers();
        if(list.isEmpty()){
            System.out.println("No registered customers.");
            return;
        }
        for(Customer c:list){
            double outstanding=0;
            for(LoanAccount acc:c.getLoanAccounts()){
                outstanding+=acc.getTotalLoanBalance();
            }
            System.out.println("User: " + c.getUserId() + "| Name: " + c.getName() + " | Income: " + c.getAnnualIncome() + " | Credit: " + c.getCreditScore() + " | Loans: " +  c.getLoanAccounts().size() + " | Outstanding:"+outstanding);
        }
    }

    private static void listCreditLogs(){
        if(creditLogs.isEmpty()){
            System.out.println("No credit activity yet.");
            return;
        }
        for(CreditScoreLog log:creditLogs){
            System.out.println("Customer: "+ log.getCustomerId() + "| Payment:" + log.getPaymentId() + "| Delta:" + log.getDelta() + "| New:"  + log.getNewScore() + "| Reason:" + log.getReason() + "| Recorded:" + log.getRecordedAt().format(LOG_FORMAT));
        }
    }

    private static void handleCustomerRegistration(Scanner sc){
        System.out.print("Enter user id: ");
        String userId=sc.nextLine();
        if(findCustomer(userId)!=null){
            System.out.println("User already exists.");
            return;
        }
        System.out.print("Enter name: ");
        String name=sc.nextLine();
        System.out.print("Enter email (must end with @gmail.com): ");
        String email=sc.nextLine();
        System.out.print("Enter password (6 characters minimum): ");
        String password=sc.nextLine();
        System.out.print("Enter annual income: ");
        double income=Double.parseDouble(sc.nextLine());
        System.out.print("Enter phone (10 digits): ");
        String phone=sc.nextLine();
        System.out.print("Enter address: ");
        String address=sc.nextLine();
        Validation validator=new Validation();
        if(!validator.isValidEmail(email) || !validator.isValidPassword(password) || !validator.isvalidMobile(phone)){
            System.out.println("Invalid Credentials.");
            return;
        }   
        Customer customer=new Customer(userId,name,email,password,income,phone,address);
        customers.add(customer);
        System.out.println("Customer registered successfully.");
    }

    private static void handleCustomerLogin(Scanner sc){
        System.out.print("Enter user id: ");
        String userId=sc.nextLine();
        System.out.print("Enter password: ");
        String password=sc.nextLine();
        Customer customer=authenticateCustomer(userId,password);
        if(customer==null){
            System.out.println("Invalid credentials.");
            return;
        }
        customerMenu(customer,sc);
    }

    private static void customerMenu(Customer customer,Scanner sc){
        while(true){
            System.out.println("\n Customer Menu");
            System.out.println("1. Apply loan");
            System.out.println("2. Check application status");
            System.out.println("3. Pay EMI");
            System.out.println("4. Pay principal");
            System.out.println("5. Check balance");
            System.out.println("6. Payment history");
            System.out.println("7. Total EMI paid");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String option=sc.nextLine();
            switch(option){
                case "1":
                    applyLoanFlow(customer,sc);
                    break;
                case "2":
                    showApplicationStatus(customer);
                    break;
                case "3":
                    payEmiFlow(customer,sc);
                    break;
                case "4":
                    payPrincipalFlow(customer,sc);
                    break;
                case "5":
                    showBalanceFlow(customer,sc);
                    break;
                case "6":
                    showPaymentHistoryFlow(customer,sc);
                    break;
                case "7":
                    showTotalEmiFlow(customer,sc);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private static void applyLoanFlow(Customer customer,Scanner sc){
        System.out.print("Enter loan amount: ");
        double amount=Double.parseDouble(sc.nextLine());
        System.out.print("Enter collateral info: ");
        String collateral=sc.nextLine();
        System.out.print("Enter collateral value: ");
        double collateralValue=Double.parseDouble(sc.nextLine());
        String applicationId=UUID.randomUUID().toString();
        LoanApplication application=customer.applyLoan(applicationId,amount,collateral,collateralValue);
        applications.add(application);
        System.out.println("Loan application submitted with id "+application.getApplicationId()+". Status: "+application.getStatus());
    }

    private static void showApplicationStatus(Customer customer){
        List<LoanApplication>apps=customer.getApplications();
        if(apps.isEmpty()){
            System.out.println("No applications yet.");
            return;
        }
        for(LoanApplication app:apps){
            System.out.println("AppId:"+app.getApplicationId() + "| Status:"+ app.getStatus());
            if(app.getStatus()==AppStatus.REJECTED){
                System.out.printf(" | Reason:" + app.getRejectionReason());
            }
            System.out.println();
        }
    }

    private static void payEmiFlow(Customer customer,Scanner sc){
        if(customer.getLoanAccounts().isEmpty()){
            System.out.println("No approved loan accounts yet.");
            return;
        }
        listCustomerAccounts(customer);
        System.out.print("Enter account id to pay EMI: ");
        String accountId=sc.nextLine();
        LoanAccount account=customer.getLoanAccount(accountId);
        if(account==null||!account.isActive()){
            System.out.println("Account not found or inactive.");
            return;
        }
        System.out.printf("Next due: " + account.getNextEmiDate().format(DATE_FORMAT)+ " | Scheduled EMI:" + account.getEmiAmount());
        System.out.print("Enter payment amount (leave blank for scheduled EMI): ");
        String amountInput=sc.nextLine();
        double amount=amountInput.isBlank()?account.getEmiAmount():Double.parseDouble(amountInput);
        Payment payment=customer.payEMI(accountId,amount);
        if(payment==null){
            System.out.println("Payment failed.");
            return;
        }
        recordCreditChange(customer,payment);
        System.out.println("Payment recorded. Days late: "+ payment.getDaysLate());
    }

    private static void payPrincipalFlow(Customer customer,Scanner sc){
        if(customer.getLoanAccounts().isEmpty()){
            System.out.println("No approved loan accounts yet.");
            return;
        }
        listCustomerAccounts(customer);
        System.out.print("Enter account id: ");
        String accountId=sc.nextLine();
        LoanAccount account=customer.getLoanAccount(accountId);
        if(account==null||!account.isActive()){
            System.out.println("Account not found or inactive.");
            return;
        }
        System.out.print("Enter principal amount to pay: ");
        double amount=Double.parseDouble(sc.nextLine());
        Payment payment=customer.payPrincipal(accountId,amount);
        if(payment==null){
            System.out.println("Payment failed.");
            return;
        }
        System.out.println("Principal payment recorded.");
    }

    private static void showBalanceFlow(Customer customer,Scanner sc){
        if(customer.getLoanAccounts().isEmpty()){
            System.out.println("No loan accounts.");
            return;
        }
        listCustomerAccounts(customer);
        System.out.print("Enter account id to check balance: ");
        String accountId=sc.nextLine();
        LoanAccount account=customer.getLoanAccount(accountId);
        if(account==null){
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Principal balance: " + account.getPrincipalBalance() + "| Total loan balance (with interest): " +account.getTotalLoanBalance());
    }

    private static void showPaymentHistoryFlow(Customer customer,Scanner sc){
        if(customer.getLoanAccounts().isEmpty()){
            System.out.println("No loan accounts.");
            return;
        }
        listCustomerAccounts(customer);
        System.out.print("Enter account id to view history: ");
        String accountId=sc.nextLine();
        List<Payment>history=customer.getPaymentHistory(accountId);
        if(history.isEmpty()){
            System.out.println("No payments yet.");
            return;
        }
        for(Payment payment:history){
            System.out.println(payment.getDetails());
        }
    }

    private static void showTotalEmiFlow(Customer customer,Scanner sc){
        if(customer.getLoanAccounts().isEmpty()){
            System.out.println("No loan accounts.");
            return;
        }
        listCustomerAccounts(customer);
        System.out.print("Enter account id to total EMIs: ");
        String accountId=sc.nextLine();
        System.out.println("Total EMI paid:" + customer.getTotalEMIPaid(accountId));
    }

    private static void listCustomerAccounts(Customer customer){
        for(LoanAccount acc:customer.getLoanAccounts()){
            System.out.println("Account:" + acc.getAccountId() + "| Balance:" + acc.getTotalLoanBalance() +  "| Next Due:" + acc.getNextEmiDate().format(DATE_FORMAT));
        }
    }

    private static void recordCreditChange(Customer customer,Payment payment){
        int delta=payment.getCreditDelta();
        if(delta==0){
            return;
        }
        int prev=customer.getCreditScore();
        int latest=customer.updateCreditScore(delta);
        String reason=payment.getType()==PaymentType.EMI?(payment.getDaysLate()==0?"On-time EMI":"Late EMI by "+payment.getDaysLate()+" days"):"Principal repayment";
        creditLogs.add(new CreditScoreLog(UUID.randomUUID().toString(),customer.getUserId(),payment.getPaymentId(),prev,delta,latest,reason));
    }

    private static Customer authenticateCustomer(String userId,String password){
        Customer customer=findCustomer(userId);
        if(customer!=null && customer.checkPassword(password)){
            return customer;
        }
        return null;
    }

    private static Customer findCustomer(String userId){
        for(Customer customer:customers){
            if(customer.getUserId().equals(userId)){
                return customer;
            }
        }
        return null;
    }
}
