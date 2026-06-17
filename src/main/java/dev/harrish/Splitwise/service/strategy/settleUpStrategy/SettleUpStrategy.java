package dev.harrish.Splitwise.service.strategy.settleUpStrategy;

import dev.harrish.Splitwise.entity.Expense;
import dev.harrish.Splitwise.entity.SettlementTransaction;

import java.util.List;

public interface SettleUpStrategy
{
    List <SettlementTransaction> getSettlementTransactions(List <Expense> expenses);
}
