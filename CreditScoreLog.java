import java.time.*;
import java.util.*;
class CreditScoreLog {
    private String logId;
    private String customerId;
    private String paymentId;
    private Integer previousScore;
    private Integer delta;
    private Integer newScore;
    private String reason;
    private LocalDateTime recordedAt;

    public CreditScoreLog(String logId,String customerId,String paymentId,Integer previousScore,Integer delta,Integer newScore,String reason){
        this.logId=logId;
        this.customerId=customerId;
        this.paymentId=paymentId;
        this.previousScore=previousScore;
        this.delta=delta;
        this.newScore=newScore;
        this.reason=reason;
        this.recordedAt=LocalDateTime.now();
    }

    public String getCustomerId(){
        return customerId;
    }

    public String getPaymentId(){
        return paymentId;
    }

    public Integer getDelta(){
        return delta;
    }

    public Integer getNewScore(){
        return newScore;
    }

    public String getReason(){
        return reason;
    }

    public LocalDateTime getRecordedAt(){
        return recordedAt;
    }

    public static List<CreditScoreLog>getHistory(String custId,List<CreditScoreLog>logs){
        List<CreditScoreLog>result=new ArrayList<>();
        for(CreditScoreLog log:logs){
            if(log.getCustomerId().equals(custId)){
                result.add(log);
            }
        }
        return result;
    }
}
