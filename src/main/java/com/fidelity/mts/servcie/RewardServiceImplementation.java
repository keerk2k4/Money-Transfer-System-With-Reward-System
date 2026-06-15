package com.fidelity.mts.servcie;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fidelity.mts.entity.RewardHistory;
import com.fidelity.mts.entity.TransactionLog;
import com.fidelity.mts.enums.TransactionStatus;
import com.fidelity.mts.repo.RewardHistoryRepo;

@Service
public class RewardServiceImplementation implements RewardService {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    private static final BigDecimal MINIMUM_ELIGIBLE_AMOUNT = BigDecimal.valueOf(100);

    @Autowired
    private RewardHistoryRepo rewardHistoryRepo;

    @Override
    public RewardHistory recordReward(TransactionLog transactionLog) {
        int points = calculateRewardPoints(transactionLog);
        if (points <= 0) {
            return null;
        }

        RewardHistory history = new RewardHistory(
                transactionLog.getId(),
                transactionLog.getFromAccountId(),
                points,
                transactionLog.getAmount());

        return rewardHistoryRepo.save(history);
    }

    @Override
    public List<RewardHistory> findByAccountId(Long accountId) {
        return rewardHistoryRepo.findByAccountId(accountId);
    }

    private int calculateRewardPoints(TransactionLog transactionLog) {
        if (transactionLog == null) {
            return 0;
        }
        if (transactionLog.getStatus() != TransactionStatus.SUCCESS) {
            return 0;
        }
        if (transactionLog.getFromAccountId().equals(transactionLog.getToAccountId())) {
            return 0;
        }
        if (transactionLog.getAmount() == null || transactionLog.getAmount().compareTo(MINIMUM_ELIGIBLE_AMOUNT) <= 0) {
            return 0;
        }

        return transactionLog.getAmount()
                .divideToIntegralValue(HUNDRED)
                .intValue();
    }
}
