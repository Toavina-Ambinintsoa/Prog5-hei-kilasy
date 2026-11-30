package hei.school;

import org.springframework.stereotype.Component;

@Component
public class SendSms {
    public void send(String phone, String message) {
        System.out.println("[SMS] " + phone + " : " + message);
    }
}