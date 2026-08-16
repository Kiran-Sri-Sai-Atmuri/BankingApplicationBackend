package com.banking.cardservice.repository;

import com.banking.cardservice.modal.Cards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<Cards,Long> {
    Optional<Cards> findByCardNumber(String cardNumber);
}
