package com.rajnibhatia.smartbabysitting.repository;

import com.rajnibhatia.smartbabysitting.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
