import strategy.ErrorStrategy;
import strategy.TimeBasedErrorStrategy;

public class CircuitBreakerContext {
    BreakerStatus staus;
    Map<ServiceEnum,ServiceContext>services;
    ErrorStrategy strategy = TimeBasedErrorStrategy();
    BreakerStatus status;
    public void getRespone(ServiceRequest){
        int threasdhold = 0;
        long currentTime = System.currentTimeMillis();
        int timeforstateChange = currentTime - servies.get(ServiceName).stateTime;
        if(servies.state == OPEN and timeForstatechange > allowedTimforstatechange )
         strategy.getResponse(this,service,errorLast10min);
        else if(servies.state == OPEN and timeForstatechange < allowedTimefor statechange)
                return error;


    }

    public BreakerStatus getStaus() {
        return staus;
    }

    public ErrorStrategy getStrategy() {
        return strategy;
    }

    public BreakerStatus getStatus() {
        return status;
    }

    public void setStaus(BreakerStatus staus) {
        this.staus = staus;
    }

    public void setStrategy(ErrorStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStatus(BreakerStatus status) {
        this.status = status;
    }
}
