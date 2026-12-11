package com.inquizi.razorpay_project.merchant_service.service;

import com.inquizi.razorpay_project.merchant_service.dto.request.LoginRequest;
import com.inquizi.razorpay_project.merchant_service.dto.request.MerchantSignupRequest;
import com.inquizi.razorpay_project.merchant_service.dto.response.LoginResponse;
import com.inquizi.razorpay_project.merchant_service.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);

    LoginResponse login(LoginRequest request);
}
