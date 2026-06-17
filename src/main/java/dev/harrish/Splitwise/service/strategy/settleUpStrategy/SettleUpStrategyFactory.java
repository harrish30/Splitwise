package dev.harrish.Splitwise.service.strategy.settleUpStrategy;

public class SettleUpStrategyFactory
{
    public static SettleUpStrategy getSettleUpStrategy(SettleUpStrategyName settleUpStrategyName)
    {
        return switch (settleUpStrategyName)
        {
            case MINIMUM_TRANSACTION_SETTLEMENT_STRATEGY -> new MinimumTransactionSettlementStrategy();
        };
    }
}
