package com.Harsh.Bill.Generate.Service;


import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WhatsappService {
    @Value("${twilio.phone.number}")
    String fromNumber;
    public void sendWhatsappMsg(String toNumber, String messageBody) {

        Message message = Message.creator(
                new PhoneNumber(toNumber),
                new PhoneNumber(fromNumber),
                messageBody
        ).create();

        System.out.println("Message sent: " + message.getSid());
    }
}