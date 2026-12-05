package strategy;

public class TimeBasedErrorStrategy implements ErrorStrategy{


    @Override
    public Response getResponse(CircuitBreakerContext context,int threshold,int errorRate, Service Object) {
        synchronized (object ){
            int allowedHalfOpenRequest = object.serviceHalfOpen;
            if(context.getStaus == HALF OPEN || CLOSED){
                object = callService();/* time based locking */
                if(serviceTimedOut)errorRate++;
                IF(HALF_OPEN){
                    if(allowedHalfOpenRequest==0 ){
                        context.setState(BreakerStaus.CLOSED);
                    }
                    else{
                        context.setState(BreakerStaus.OPEN);
                        return error;

                    }
                }
                else{
                    if(thresold > error);
                    else context.setState(OPEN),return error;
                }
         return response ;

            }
          return error;


        }
    }
}
