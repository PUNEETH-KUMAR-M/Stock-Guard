package com.stockguard.inventory;

import com.stockguard.common.enums.AlertType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByType(AlertType type);
}
