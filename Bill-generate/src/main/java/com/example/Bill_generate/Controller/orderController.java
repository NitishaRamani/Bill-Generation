package com.example.Bill_generate.Controller;

import com.example.Bill_generate.Model.Order;
import com.example.Bill_generate.Service.EmailService;
import com.example.Bill_generate.Service.OrderService;
import com.example.Bill_generate.Service.WhatsAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.nio.file.Files;

@RestController
@RequestMapping("/api/order")
public class  orderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private EmailService emailService;


    @Autowired
    WhatsAppService WhatsAppService;

    // Create order + save + append to single CSV
    @PostMapping("/create")
    public ResponseEntity<String> createOrder(@RequestBody Order order ,@RequestParam String phone)
            throws Exception {
        // Save + Generate CSV
        String filePath = orderService.createOrderAndGenerateCSV(order);

        emailService.sendProductReport(filePath, false);
        // Build WhatsApp message
        String msg =
                "Order Confirmed! 🎉\n\n" +
                        "Customer: " + order.getName() + "\n" +
                        "Product: " + order.getProd_name() + "\n" +
                        "Qty: " + order.getQty() + "\n" +
                        "Price: ₹" + order.getPrice() + "\n" +
                        "GST: ₹" + order.getGst() + "\n" +
                        "Total: ₹" + order.getTotal_amount();

        // Send WhatsApp automatically
        String waResponse = WhatsAppService.sendMessage(phone, msg);

        return ResponseEntity.ok("Order created, CSV updated & WhatsApp Sent → " + waResponse);
    }


    // Download the ONE full CSV (no @PathVariable)
    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadBill() throws Exception {

        File file = orderService.getCSVFile();

        byte[] data = Files.readAllBytes(file.toPath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=orders.csv")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);

    }
}