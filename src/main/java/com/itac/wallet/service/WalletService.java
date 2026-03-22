package com.itac.wallet.service;

import com.itac.wallet.dto.TransactionRequest;
import com.itac.wallet.entity.TranscationHistory;
import com.itac.wallet.entity.Wallet;
import com.itac.wallet.exceptions.ResourceNotFoundException;
import com.itac.wallet.entity.TranscationHistory.TransactionType;
import com.itac.wallet.repository.TranscationHistoryRespository;
import com.itac.wallet.repository.WalletRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final TranscationHistoryRespository transactionRepository;

    // ✅ Get Balance
    public BigDecimal getBalance(String uid) {
        Wallet wallet = walletRepository.findByUid(uid)
                .orElseThrow(() -> new ResourceNotFoundException("Wallet does not exist"));
        return wallet.getBalance();
    }

    // ✅ Deposit / Withdraw
    @Transactional
    public String process(TransactionRequest request) {

        Wallet wallet = walletRepository.findByUidForUpdate(request.getValletId())
                .orElse(null);

        // 🧠 Case: Wallet not exists
        if (wallet == null) {

            if (request.getOperationType() != TransactionType.DEPOSIT) {
                throw new ResourceNotFoundException("Wallet does not exist. Please deposit first.");
            }

            wallet = new Wallet();
            wallet.setUid(request.getValletId());
            wallet.setBalance(request.getAmount());

            walletRepository.save(wallet);

        } else {

            switch (request.getOperationType()) {

                case DEPOSIT:
                    wallet.setBalance(wallet.getBalance().add(request.getAmount()));
                    break;

                case WITHDRAW:
                    if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                        throw new IllegalArgumentException("Insufficient balance");
                    }
                    wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
                    break;
            }

            walletRepository.save(wallet);
        }

        // ✅ Save transaction history
        TranscationHistory tx = new TranscationHistory();
        tx.setWallet(wallet);
        tx.setAction(request.getOperationType());
        tx.setAmount(request.getAmount());

        transactionRepository.save(tx);

        return "Transaction successful";
    }
}