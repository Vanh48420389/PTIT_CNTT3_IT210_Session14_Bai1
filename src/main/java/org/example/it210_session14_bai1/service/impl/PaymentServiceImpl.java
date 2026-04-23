package org.example.it210_session14_bai1.service.impl;

import org.example.it210_session14_bai1.model.dto.OrderDAO; // Đổi lại package import nếu bạn chuyển thư mục
import org.example.it210_session14_bai1.model.dto.WalletDAO;
import org.example.it210_session14_bai1.model.entity.Order;
import org.example.it210_session14_bai1.model.entity.Wallet;
import org.example.it210_session14_bai1.service.PaymentService;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManagerFactory; // Dùng jakarta cho Spring Boot 3+

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private OrderDAO orderDAO;

    @Autowired
    private WalletDAO walletDAO;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public void processPayment(Long orderId, Long walletId, double totalAmount) {

        SessionFactory sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = orderDAO.findById(session, orderId);
            if (order == null) throw new RuntimeException("Không tìm thấy đơn hàng!");
            order.setStatus("PAID");
            orderDAO.update(session, order);


            Wallet wallet = walletDAO.findById(session, walletId);
            if (wallet == null) throw new RuntimeException("Không tìm thấy ví!");
            if (wallet.getBalance() < totalAmount) throw new RuntimeException("Số dư không đủ!");

            wallet.setBalance(wallet.getBalance() - totalAmount);
            walletDAO.update(session, wallet);

            transaction.commit();
            System.out.println("Thanh toán thành công!");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Đã Rollback dữ liệu an toàn!");
            }
            throw new RuntimeException("Lỗi giao dịch: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}