package strategy;

public interface ErrorStrategy {
    public void getResponse(CircuitBreakerContext context);
}
