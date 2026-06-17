package dev.harrish.Splitwise.service;

import dev.harrish.Splitwise.entity.SettlementTransaction;
import java.util.List;

public interface GroupService
{
    List<SettlementTransaction> settleUp(int groupId);
}
