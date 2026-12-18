package com.fundledger.repository;

import com.fundledger.model.FundTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FundTransactionRepository
        extends JpaRepository<FundTransaction, Long> {

    List<FundTransaction> findByFundId(Long fundId);

    List<FundTransaction> findByInvestorId(Long investorId);

    Optional<FundTransaction> findByIdAndFundClientId(
            Long id, Long clientId);

    List<FundTransaction> findByFundClientId(Long clientId);
}
