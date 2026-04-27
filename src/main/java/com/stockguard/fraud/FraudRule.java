package com.stockguard.fraud;

import com.stockguard.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "fraud_rules")
public class FraudRule extends BaseEntity {

    @Column(name = "rule_name", nullable = false)
    private String ruleName;
    @Column(name = "rule_code", nullable = false, unique = true)
    private String ruleCode;
    @Column(nullable = false)
    private Integer score;
    @Column(name = "is_active", nullable = false)
    private boolean active = true;
}
