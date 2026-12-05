package strategy;

import entities.SplitValue;
import entities.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ExactSplitingStrategy implements SplitStrategy{
    @Override
    public List<SplitValue> split(Double amount, User paidBy, List<User> participants, List<SplitValue> splitValueList) throws  Exception {
        List <SplitValue> participantShare  = new ArrayList<>();

        if(amount <= 0){
            throw new Exception("value is less than 0 ");
        }
        if(participants.isEmpty()){
            throw new Exception("particiant size = 0 ");

        }
        Double splitAmount = amount/ participants.size();
        for(User participantUser: participants){
            if(!(Objects.equals(paidBy.getId(), participantUser.getId())) ){
                participantShare.add(new SplitValue(participantUser,splitAmount));
            }
        }
        return participantShare;
    }
}
