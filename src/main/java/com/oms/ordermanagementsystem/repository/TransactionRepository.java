package com.oms.ordermanagementsystem.repository;

import com.oms.ordermanagementsystem.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountId(Long accountId);

    @Query("SELECT t FROM Transaction t WHERE t.accountId = :accountId AND t.transactionDate BETWEEN :start AND :end")
    List<Transaction> findByAccountIdAndDateBetween(@Param("accountId") Long accountId,
                                                    @Param("start") LocalDateTime start,
                                                    @Param("end") LocalDateTime end);

//    List<Transaction> findByAccountIdAndDateBetween(Long accountId, LocalDateTime start, LocalDateTime end);

}
