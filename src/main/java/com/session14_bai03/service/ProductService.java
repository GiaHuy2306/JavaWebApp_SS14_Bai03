package com.session14_bai03.service;

import com.session14_bai03.model.Product;
import jakarta.persistence.LockModeType;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public void placeOrder(Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Khóa bản ghi sản phẩm
            Product product = session.find(
                    Product.class,
                    productId,
                    LockModeType.PESSIMISTIC_WRITE
            );

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            if (product.getStock() < quantity) {
                throw new RuntimeException("Hết hàng");
            }

            // Trừ kho
            product.setStock(product.getStock() - quantity);

            // Tạo đơn hàng
            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);
            session.persist(order);

            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("Hệ thống đang bận, vui lòng thử lại sau");

        } finally {
            session.close();
        }
    }
}
