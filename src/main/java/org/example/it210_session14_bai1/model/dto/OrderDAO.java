package org.example.it210_session14_bai1.model.dto;

import org.example.it210_session14_bai1.model.entity.Order;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDAO {
    public Order findById(Session session, Long orderId) {
        return session.find(Order.class, orderId);
    }

    public void update(Session session, Order order) {
        session.merge(order);
    }
}