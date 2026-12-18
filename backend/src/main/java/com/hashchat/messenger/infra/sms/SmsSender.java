package com.hashchat.messenger.infra.sms;

public interface SmsSender {
    void sendSms(String phone, String text);
}
