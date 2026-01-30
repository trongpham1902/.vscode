package edu.poly.hello.hello.dao.lab6java5;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.poly.hello.hello.entity.lab6java5.OrderDetail;

public interface OrderDetailDAO extends JpaRepository<OrderDetail, Long> {
}
