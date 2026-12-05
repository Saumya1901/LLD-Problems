package strategy;

import entities.SplitValue;
import entities.User;

import java.util.List;

public interface SplitStrategy {
    List<SplitValue> split(Double amount , User paidBy , List<User>participants , List<SplitValue>splitValueList) throws  Exception;
}
