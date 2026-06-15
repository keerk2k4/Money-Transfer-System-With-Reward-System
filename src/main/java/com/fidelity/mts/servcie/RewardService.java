package com.fidelity.mts.servcie;

import java.util.List;
import com.fidelity.mts.entity.RewardHistory;
import com.fidelity.mts.entity.TransactionLog;

public interface RewardService {

    RewardHistory recordReward(TransactionLog transactionLog);
    List<RewardHistory> findByAccountId(Long accountId);
}
