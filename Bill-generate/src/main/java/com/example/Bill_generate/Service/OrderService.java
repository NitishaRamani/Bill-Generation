package com.example.Bill_generate.Service;

import com.example.Bill_generate.Model.Order;
import com.example.Bill_generate.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private WhatsAppService whatsappService; // ✅ Injected properly

    private final String BILL_FOLDER = "bills/";
    private final String BILL_FILE = BILL_FOLDER + "orders.csv";

    public String createOrderAndGenerateCSV(Order order) throws Exception {

        // Calculate GST (18%)
        double gst = order.getPrice() * 0.18;
        order.setGst(gst);

        // Calculate total amount
        double totalAmount = order.getPrice() + gst;
        order.setTotal_amount(totalAmount);

        // Save to DB
        Order savedOrder = orderRepo.save(order);

        // Ensure folder exists
        File folder = new File(BILL_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(BILL_FILE);
        boolean fileExists = file.exists();

        FileWriter writer = new FileWriter(BILL_FILE, true);

        if (!fileExists) {
            writer.write("Order ID,Customer Name,Product Name,Quantity,Price,GST,Total Amount\n");
        }

        writer.write(
                savedOrder.getId() + "," +
                        savedOrder.getName() + "," +
                        savedOrder.getProd_name() + "," +
                        savedOrder.getQty() + "," +
                        savedOrder.getPrice() + "," +
                        savedOrder.getGst() + "," +
                        savedOrder.getTotal_amount() + "\n"
        );

        writer.close();

        // ✅ Send WhatsApp message
        if (order.getPhone() != null && !order.getPhone().isEmpty()) {
            try {
                String msg = "Hello " + savedOrder.getName() +
                        "! Your order " + savedOrder.getId() +
                        " for " + savedOrder.getProd_name() +
                        " is confirmed. Total: ₹" + savedOrder.getTotal_amount();

                String response = whatsappService.sendMessage(order.getPhone(), msg); // ✅ Instance method
                System.out.println("WhatsApp Response: " + response);

            } catch (Exception e) {
                System.err.println("Failed to send WhatsApp message: " + e.getMessage());
            }
        } else {
            System.out.println("Phone number is missing, WhatsApp message skipped.");
        }

        return BILL_FILE;
    }

    public File getCSVFile() throws Exception {
        File file = new File(BILL_FILE);
        if (!file.exists()) {
            throw new Exception("Bill CSV file not found!");
        }
        return file;
    }
}

