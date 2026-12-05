package entities;

import strategy.SplitStrategy;

import java.util.List;
import java.util.UUID;

public class Expense {

    private final String id;
    private Double amount;
    private List<User> participants;
    private User paidBy;
    private SplitStrategy splitStrategy;

    private Expense(ExpenseBuilder expenseBuilder) {
        this.id = UUID.randomUUID().toString();
        this.amount = expenseBuilder.getAmount();
        this.participants = expenseBuilder.getParticipants();
        this.paidBy = expenseBuilder.getPaidBy();
        this.splitStrategy = expenseBuilder.getSplitStrategy();
    }

    public String getId() {
        return id;
    }


    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public List<User> getParticipants() {
        return participants;
    }

    public void setParticipants(List<User> participants) {
        this.participants = participants;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }

    public SplitStrategy getSplitStrategy() {
        return splitStrategy;
    }

    public void setSplitStrategy(SplitStrategy splitStrategy) {
        this.splitStrategy = splitStrategy;
    }

    public static class ExpenseBuilder {
        private Double amount;
        private List<User> participants;
        private User paidBy;
        private SplitStrategy splitStrategy;

        public ExpenseBuilder() {
        }

        public Double getAmount() {
            return amount;
        }

        public List<User> getParticipants() {
            return participants;
        }

        public User getPaidBy() {
            return paidBy;
        }

        public SplitStrategy getSplitStrategy() {
            return splitStrategy;
        }

        public ExpenseBuilder setAmount(Double amount) {
            this.amount = amount;
            return this;
        }

        public ExpenseBuilder setParticipant(List<User> participant) {
            this.participants = participant;
            return this;
        }

        public ExpenseBuilder setPaidBy(User paidBy) {
            this.paidBy = paidBy;
            return this;
        }

        public ExpenseBuilder setSplitStrategy(SplitStrategy splitStrategy) {
            this.splitStrategy = splitStrategy;
            return this;
        }

        public Expense build() throws Exception {
            if (splitStrategy == null) {
                throw new Exception("split strategy cannot be null");
            }
            return new Expense(this);
        }

    }
}
