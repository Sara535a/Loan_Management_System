import java.time.*;
import java.util.*;
class EMIScheduler {
    private String scheduleId;
    private String accountId;
    private Integer installmentNo;
    private LocalDate dueDate;
    private Double emiAmount;
    private Double principalComponent;
    private Double interestComponent;
    private Boolean isPaid;
    private LocalDateTime paidOn;

    public EMIScheduler(String scheduleId,String accountId,Integer installmentNo,LocalDate dueDate,Double emiAmount){
        this.scheduleId=scheduleId;
        this.accountId=accountId;
        this.installmentNo=installmentNo;
        this.dueDate=dueDate;
        this.emiAmount=emiAmount;
        this.isPaid=false;
    }

    public static List<EMIScheduler>generateSchedule(LoanAccount account){
        List<EMIScheduler>list=new ArrayList<>();
        LocalDate date=account.getStartDate();
        for(int i=1;i<=account.getTenureMonths();i++){
            list.add(new EMIScheduler(UUID.randomUUID().toString(),account.getAccountId(),i,date.plusMonths(i),account.calculateEMI()));
        }
        return list;
    }

    public void markPaid(){
        isPaid=true;
        paidOn=LocalDateTime.now();
    }
}
