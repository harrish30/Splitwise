package dev.harrish.Splitwise.service;

import dev.harrish.Splitwise.entity.Group;
import dev.harrish.Splitwise.entity.SettlementTransaction;
import dev.harrish.Splitwise.repository.GroupRepository;
import dev.harrish.Splitwise.service.strategy.settleUpStrategy.SettleUpStrategy;
import dev.harrish.Splitwise.service.strategy.settleUpStrategy.SettleUpStrategyFactory;
import dev.harrish.Splitwise.service.strategy.settleUpStrategy.SettleUpStrategyName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GroupServiceImpl implements GroupService
{
    @Autowired
    private GroupRepository groupRepository;

    public List<SettlementTransaction> settleUp(int groupId)
    {
        SettleUpStrategy settleUpStrategy = SettleUpStrategyFactory.getSettleUpStrategy(SettleUpStrategyName.MINIMUM_TRANSACTION_SETTLEMENT_STRATEGY);
        Group savedGroup = groupRepository.findById(groupId).get();
        return settleUpStrategy.getSettlementTransactions(savedGroup.getExpenses());
    }
}
