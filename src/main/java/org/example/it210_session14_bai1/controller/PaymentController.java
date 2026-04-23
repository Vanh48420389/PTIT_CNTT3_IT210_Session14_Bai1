package org.example.it210_session14_bai1.controller;

import org.example.it210_session14_bai1.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Sử dụng RestController của Spring thay vì WebServlet
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Định nghĩa API nhận request POST
    @PostMapping("/process")
    public ResponseEntity<String> processPayment(
            @RequestParam Long orderId,
            @RequestParam Long walletId,
            @RequestParam double amount) {

        try {
            // Gọi tầng Service xử lý logic
            paymentService.processPayment(orderId, walletId, amount);

            // Trả về kết quả HTTP 200 OK
            return ResponseEntity.ok("Thanh toán thành công!");
        } catch (Exception e) {
            // Trả về kết quả HTTP 400 Bad Request nếu có lỗi (ví dụ: thiếu tiền, không tìm thấy ID)
            return ResponseEntity.badRequest().body("Giao dịch thất bại: " + e.getMessage());
        }
    }
}