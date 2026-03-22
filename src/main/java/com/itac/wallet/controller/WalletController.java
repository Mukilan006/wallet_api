package com.itac.wallet.controller;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itac.wallet.dto.TransactionRequest;
import com.itac.wallet.response.ApiResponse;
import com.itac.wallet.service.WalletService;
import com.itac.wallet.utility.ResponseUtility;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class WalletController {
    
    private final WalletService walletService;
    /**
     * @param string uid
     * @return Wallet Balance
     */
    @GetMapping("/wallet/{uid}")
    public ResponseEntity<ApiResponse<Object>> getBalance(@PathVariable String uid) {

        BigDecimal balance = walletService.getBalance(uid);
        return ResponseUtility.success(Map.of("balance",balance), "Your Wallet Balance");
    }
    @GetMapping("/wallet")
    public ResponseEntity<ApiResponse<Object>> handleMissingUid() {
        return ResponseUtility.error("UID path variable is required", HttpStatus.BAD_REQUEST);
    }                                   

    /**
     * @param TranscationRequest transcationRequest
     * @return Wallet Transcation Status
     */
    @PostMapping("/wallet")
    public ResponseEntity<ApiResponse<Object>> process(@Valid @RequestBody TransactionRequest request) {

        String message = walletService.process(request);
        return ResponseUtility.success(Map.of(), message);
    }
}
