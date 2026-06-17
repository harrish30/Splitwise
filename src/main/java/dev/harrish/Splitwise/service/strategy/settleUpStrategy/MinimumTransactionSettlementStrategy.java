package dev.harrish.Splitwise.service.strategy.settleUpStrategy;

import dev.harrish.Splitwise.dto.UserAmount;
import dev.harrish.Splitwise.entity.*;

import java.util.*;

public class MinimumTransactionSettlementStrategy implements SettleUpStrategy
{
    @Override
    public List<SettlementTransaction> getSettlementTransactions(List<Expense> expenses)
    {
        //todo : complete this method on your own -> done
        Map<User, Double> outstandingBalances = getOutstandingBalances(expenses);

        // Comparator for min heap (ascending order)
        Comparator<UserAmount> minHeapComparator = Comparator.comparingDouble(UserAmount::getAmount);
        // Comparator for max heap (descending order)
        Comparator<UserAmount> maxHeapComparator = Comparator.comparingDouble(UserAmount::getAmount).reversed();
        // Max heap
        PriorityQueue<UserAmount> maxHeap = new PriorityQueue<>(maxHeapComparator);
        // Min heap
        PriorityQueue<UserAmount> minHeap = new PriorityQueue<>(minHeapComparator);

        for (Map.Entry<User, Double> outstandingBalance : outstandingBalances.entrySet())
        {
            User user = outstandingBalance.getKey();
            double amount = outstandingBalance.getValue();

            UserAmount userAmount = new UserAmount();
            userAmount.setUser(user);
            userAmount.setAmount(amount);

            if (amount < 0)
            {
                minHeap.add(userAmount);  // borrowers
            }
            else if (amount > 0)
            {
                maxHeap.add(userAmount);  // lenders
            }
            else //amount == 0
            {
                System.out.println("user does not need to participate in settle up");
            }
        }

        List<SettlementTransaction> settlementTransactions = new ArrayList<>();
        while (!minHeap.isEmpty() && !maxHeap.isEmpty())
        {
            SettlementTransaction settlementTransaction = new SettlementTransaction();

            UserAmount borrower = minHeap.poll();
            UserAmount lender = maxHeap.poll();

            double borrowerAmount = borrower.getAmount();
            double lenderAmount = lender.getAmount();

            if (Math.abs(borrowerAmount) > lenderAmount) //Lender = 500, Borrower = -1000 , borrower pays lender 500
            {
                borrower.setAmount(borrowerAmount + lenderAmount);
                minHeap.add(borrower);
                settlementTransaction.setAmount(lenderAmount);
            }
            else if (Math.abs(borrowerAmount) < lenderAmount) //Lender = 1000, Borrower = -500
            {
                lender.setAmount(lenderAmount + borrowerAmount);
                maxHeap.add(lender);
                settlementTransaction.setAmount(Math.abs(borrowerAmount));
            }
            else// Math.abs(borrower.getAmount()) == lendor.getAmount()
            //Lender = 500, Borrower = -500
            //Transaction -> Borrower to Lender 500, and both are free from settle up
            {
                System.out.println("Do nothing, both are equal");
                settlementTransaction.setAmount(lenderAmount);
            }

            settlementTransaction.setLender(lender.getUser());
            settlementTransaction.setBorrower(borrower.getUser());
            settlementTransactions.add(settlementTransaction);
        }
        return settlementTransactions;
    }

    private Map<User, Double> getOutstandingBalances(List<Expense> expenses)
    {
        Map<User, Double> outstandingBalances = new HashMap<>();
        for (Expense expense : expenses)
        {
            //currency is not sorted yet
            List<UserExpense> userExpenses = expense.getUserExpenses();
            for (UserExpense userExpense : userExpenses)
            {
                if (userExpense.getUserExpenseType().equals(UserExpenseType.PAID))
                {
                    User user = userExpense.getUser();
                    Double newAmount = userExpense.getAmount();
                    if (outstandingBalances.containsKey(user))
                    {
                        Double currentOB = outstandingBalances.get(user);
                        outstandingBalances.put(user, currentOB + newAmount);
                    }
                    else
                    {
                        outstandingBalances.put(user, newAmount);
                    }
                }
                else
                {
                    User user = userExpense.getUser();
                    Double newAmount = userExpense.getAmount();
                    if (outstandingBalances.containsKey(user))
                    {
                        Double currentOB = outstandingBalances.get(user);
                        outstandingBalances.put(user, currentOB - newAmount);
                    }
                    else
                    {
                        outstandingBalances.put(user, -newAmount);
                    }
                }
            }
        }
        return outstandingBalances;
    }
}
    /*
       1. Go through all the expenses, and find the total outstanding for each person
       2. All borrowers will go to a min heap
       3. All lendors will go to a max heap
       4. pull min from minHeap and max from maxHeap, and create a transaction
       5. Update the balances, put them back in heap
       6. Keep doing until heap is empty.


       Lendor = 500, Borrower = -500
       make both of them zero, and keep both of them out of the heap

       Lendor = 1000, Borrower = -500
       borrower will become zero, lendor will become 500 and lendor will go inside the heap again

       Lendor = 500, Borrower = -1000
       Lendor will become zero, Borrower will become -500 and Borrower will go inside the heap again
 */
