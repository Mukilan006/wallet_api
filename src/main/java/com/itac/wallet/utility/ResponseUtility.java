package com.itac.wallet.utility;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.itac.wallet.response.ApiResponse;



public class ResponseUtility {

    public static <T> ResponseEntity<ApiResponse<T>>success(T data,String message){
        return ResponseEntity.ok(new ApiResponse<>(true,message,data,HttpStatus.OK.value()));
    }

    public static <T> ResponseEntity<ApiResponse<T>>error(String message,HttpStatus status){
        return ResponseEntity.status(status).body(new ApiResponse<>(false,message,null,status.value()));
    }
    
}
