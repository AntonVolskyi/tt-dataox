package org.tt.dataox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tt.dataox.model.Client;

import java.math.BigDecimal;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("SELECT c FROM clients c WHERE c.active = true AND" +
            "(LOWER(c.email) LIKE CONCAT('%', :keyword, '%') " +
            "OR LOWER(c.name) LIKE CONCAT('%', :keyword, '%') " +
            "OR LOWER(c.address) LIKE CONCAT('%', :keyword, '%'))")
    List<Client> search(@Param("keyword") String keyword);

    List<Client> findAllByBalanceIsBetween(BigDecimal balanceAfter, BigDecimal balanceBefore);
}
