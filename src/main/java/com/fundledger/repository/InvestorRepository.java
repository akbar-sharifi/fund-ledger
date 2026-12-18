package com.fundledger.repository;

import com.fundledger.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InvestorRepository extends JpaRepository<Investor, Long> {

    List<Investor> findByClientId(Long clientId);

    Optional<Investor> findByIdAndClientId(Long id, Long clientId);
}