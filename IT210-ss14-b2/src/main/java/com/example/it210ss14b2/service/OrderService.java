package com.example.it210ss14b2.service;

package com.example.inventory.service;

import com.example.inventory.config.HibernateUtils;
import com.example.inventory.entity.Order;
import com.example.inventory.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderService {

    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // 1. Lấy order
            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Đơn hàng không tồn tại!");
            }

            // 2. Lấy product
            if (order.getProductId() == null) {
                throw new RuntimeException("Order không có productId!");
            }

            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }

            // 3. Hủy đơn
            order.setStatus("CANCELLED");

            // 4. Hoàn kho
            product.setStock(product.getStock() + order.getQuantity());

            // Không cần update() vì Hibernate tự Dirty Checking

            tx.commit();

            System.out.println("Hủy đơn thành công!");

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }

            System.out.println("Hủy đơn thất bại: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}