package com.itac.wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itac.wallet.entity.TranscationHistory;

public interface TranscationHistoryRespository  extends JpaRepository<TranscationHistory , Long>{
    
}
