package com.fidelity.mts.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fidelity.mts.entity.RewardHistory;
import com.fidelity.mts.servcie.RewardService;

@RestController
@RequestMapping("/rewards")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @GetMapping("/account/{id}")
    public ResponseEntity<List<RewardHistory>> getRewardsForAccount(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(rewardService.findByAccountId(id));
    }
}
