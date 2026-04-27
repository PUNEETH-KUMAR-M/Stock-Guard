package com.stockguard.fraud;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudRuleRepository extends JpaRepository<FraudRule, Long> {
    Optional<FraudRule> findByRuleCodeAndActiveTrue(String ruleCode);
    List<FraudRule> findByActiveTrue();
}
