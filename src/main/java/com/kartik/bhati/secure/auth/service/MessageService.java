package com.kartik.bhati.secure.auth.service;

import com.kartik.bhati.secure.auth.model.SmsRequest;
import com.kartik.bhati.secure.auth.model.SmsResponse;

import java.util.concurrent.CompletableFuture;

public interface MessageService {
    SmsResponse sendMessage(SmsRequest request);

    CompletableFuture<SmsResponse> sendMessageAsync(SmsRequest request);

    default String getProviderId() {
        return "Unknown";
    }
}
