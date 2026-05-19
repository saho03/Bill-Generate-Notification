package com.Harsh.Bill.Generate.Service;


import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

import org.springframework.stereotype.Service;

@Service
public class SmsService {


    public void sendMsg(String toNumber, String messageBody) {
        String fromNumber="+18207321317";

        Message message = Message.creator(
                new PhoneNumber(toNumber),
                new PhoneNumber(fromNumber),
                messageBody
        ).create();

        System.out.println("Message sent: " + message.getSid());
    }
}