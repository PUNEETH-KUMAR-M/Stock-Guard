package com.stockguard.fraud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FraudLogRepository extends JpaRepository<FraudLog, Long> {
    @Query("select count(f.id), coalesce(sum(f.scoreAdded),0) from FraudLog f")
    Object[] fraudSummary();
}
