import entities.Expense;
import entities.SplitValue;
import entities.User;
import strategy.SplitStrategy;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


public class SplitwiseService {
    private final ConcurrentHashMap<User, Map<User, Double>> balanceSheet;
    private final ConcurrentHashMap<String, User> userById;
    private SplitStrategy splitStrategy;

    SplitwiseService(SplitStrategy splitStrategy) {
        balanceSheet = new ConcurrentHashMap<>(new ConcurrentHashMap<>());
        userById = new ConcurrentHashMap<>();
        this.splitStrategy = splitStrategy;

    }

    public void addUser(String name, String email) {
        User user = new User(name, email);
        userById.computeIfAbsent(user.getId(), k -> user);
    }

    public void addExpenseByExactValue(
            Double amount, List<User> participants, User paidBy)  {
        try{
            Expense expense = new Expense.ExpenseBuilder().setAmount(amount).setPaidBy(paidBy).setParticipant(participants)
                    .setSplitStrategy(splitStrategy).build();
            //we can add splitStrategy instance of the type of splitvalue list
            List<SplitValue> participantsShare = splitStrategy.split(amount , paidBy,participants,null);

            for(SplitValue participantShare : participantsShare){
                if(!(Objects.equals(paidBy.getId(), participantShare.getUser().getId())))
                    balanceSheet.computeIfAbsent(paidBy, k -> new HashMap<>())
                        .merge(participantShare.getUser() , participantShare.getAmount(), Double::sum);
                balanceSheet.computeIfAbsent(participantShare.getUser(), k -> new HashMap<>())
                        .merge( paidBy, -participantShare.getAmount(), Double::sum);

            }

        }catch(Exception e){
            System.out.println("Exception was caught - Split strategy was null ");

        }

    }

    public void displayBalance(User user){
        balanceSheet.getOrDefault(user, Collections.emptyMap())
                .forEach((otherUser, amount) ->
                        System.out.println(user + " -> " + otherUser + ": " + amount)
                );

    }

    public void setSplitStrategy(SplitStrategy splitStrategy) {
        this.splitStrategy = splitStrategy;
    }
}

/*
* Simplication logic
* User A gives money to user b => + ve
* Use rb gives mndey to user c => +ve
* priotity_queueu = credits and debits
*
* for(auto : balanceSheet){
* if(value > 0 ) credits.add(user,amount);
* if(value < 0 ) debiets.add(user, amount)
* }
* while(!both queues not empty){
*   I have the higheset creditor and highest dbeitor
*  let teh highest debitor give moneyt to the creditor => create a chain with them
*
* }
* */

/*'
splity = 333

a => {{b , 333 } , { c { 333}}
b =/. {{a , - 333, } }
c = {a , -333}}

splity value = 200
'
b=> { a , -333+200}
a=> { b, 333-200}{c,333}
c => { a, -333,}{b,-200}
Final map
* */