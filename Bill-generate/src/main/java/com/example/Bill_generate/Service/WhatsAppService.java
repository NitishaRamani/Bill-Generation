package com.example.Bill_generate.Service;


import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppService {

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.auth-token}")
    private String authToken;

    @Value("${twilio.whatsapp.from}")
    private String fromNumber; // ✅ remove static

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    public String sendMessage(String toPhone, String message) { // ✅ remove static
        try {
            if (!isValid10DigitNumber(toPhone)) {
                return "❌ Invalid phone number. Must be 10 digits.";
            }

            String formattedPhone = "+91" + toPhone;

            Message twilioMessage = Message.creator(
                    new com.twilio.type.PhoneNumber("whatsapp:" + formattedPhone),
                    new PhoneNumber(fromNumber),
                    message
            ).create();

            return "✅ Message sent to " + toPhone + "! SID: " + twilioMessage.getSid();

        } catch (Exception e) {
            return "❌ Failed: " + e.getMessage();
        }
    }

    private boolean isValid10DigitNumber(String phone) {
        String digits = phone.replaceAll("\\D", "");
        return digits.length() == 10;
    }
}