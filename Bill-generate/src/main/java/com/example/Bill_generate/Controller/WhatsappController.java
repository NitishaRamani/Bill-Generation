package com.example.Bill_generate.Controller;

import com.example.Bill_generate.Service.WhatsAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/whatsapp")

public class WhatsappController {

    @Autowired
    private WhatsAppService whatsappService;

    @PostMapping("/send")
    public String sendMessage(@RequestParam String phone, @RequestParam String message) {
        return whatsappService.sendMessage(phone, message);
    }
}