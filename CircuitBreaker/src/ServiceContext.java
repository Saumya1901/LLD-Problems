import java.time.LocalDateTime;

public class ServiceContext {
    int threshold;
    int allowedHalfOpenRequest;
    int BreakerStatus ;
    LocalDateTime statusTime;
    int allowedHalfOpenTimeRequest;

    public ServiceContext(int threshold, int allowedHalfOpenRequest, int breakerStatus, LocalDateTime statusTime) {
        this.threshold = threshold;
        this.allowedHalfOpenRequest = allowedHalfOpenRequest;
        BreakerStatus = breakerStatus;
        this.statusTime = statusTime;
    }

    public int getThreshold() {
        return threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    public int getAllowedHalfOpenRequest() {
        return allowedHalfOpenRequest;
    }

    public void setAllowedHalfOpenRequest(int allowedHalfOpenRequest) {
        this.allowedHalfOpenRequest = allowedHalfOpenRequest;
    }

    public int getBreakerStatus() {
        return BreakerStatus;
    }

    public void setBreakerStatus(int breakerStatus) {
        BreakerStatus = breakerStatus;
    }

    public LocalDateTime getStatusTime() {
        return statusTime;
    }

    public void setStatusTime(LocalDateTime statusTime) {
        this.statusTime = statusTime;
    }
}
