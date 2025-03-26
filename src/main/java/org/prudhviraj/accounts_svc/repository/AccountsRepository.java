package org.prudhviraj.accounts_svc.repository;

import jakarta.transaction.Transactional;
import org.prudhviraj.accounts_svc.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts,Long> {
    Optional<Accounts> findByCustomerId(Long customerId);

    Optional<Accounts> findByAccountNumber(Long accountNumber);
    @Transactional
    @Modifying
    void deleteByCustomerId(Long customerId);
}
