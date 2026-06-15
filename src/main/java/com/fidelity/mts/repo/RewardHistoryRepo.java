package com.fidelity.mts.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.fidelity.mts.entity.RewardHistory;

@Repository
public interface RewardHistoryRepo extends JpaRepository<RewardHistory, Long> {
    List<RewardHistory> findByAccountId(Long accountId);
}
