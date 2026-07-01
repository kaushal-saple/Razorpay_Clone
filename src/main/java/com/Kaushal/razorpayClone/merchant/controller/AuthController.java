package com.Kaushal.razorpayClone.merchant.controller;

import com.Kaushal.razorpayClone.merchant.dto.request.MerchantSignupRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.MerchantResponse;
import com.Kaushal.razorpayClone.merchant.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    ResponseEntity<MerchantResponse> signup(@RequestBody @Valid MerchantSignupRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                authService.signup(request)
        );

    }
}
