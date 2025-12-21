package com.ecommerce.project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import javax.smartcardio.Card;

public interface CartRepository extends JpaRepository<Card, Long> {
}
