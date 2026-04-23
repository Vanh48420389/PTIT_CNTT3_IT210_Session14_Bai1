package org.example.it210_session14_bai1.model.dto;

import org.example.it210_session14_bai1.model.entity.Wallet;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class WalletDAO {
    public Wallet findById(Session session, Long walletId) {
        return session.find(Wallet.class, walletId);
    }

    public void update(Session session, Wallet wallet) {
        session.merge(wallet);
    }
}