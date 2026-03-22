package com.itac.wallet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.itac.wallet.entity.Wallet;
import jakarta.persistence.LockModeType;





public interface WalletRepository extends JpaRepository<Wallet, Long>{

    Optional<Wallet> findByUid(String uid);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT w FROM Wallet w WHERE w.uid = :uid")
    Optional<Wallet> findByUidForUpdate(@Param("uid") String uid);
    
}
