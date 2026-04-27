package com.stockguard.fraud;

import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.order.Order;
import com.stockguard.order.OrderRepository;
import com.stockguard.order.ReturnRequestRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FraudService {

    private static final int FRAUD_THRESHOLD = 70;

    private final FraudRuleRepository fraudRuleRepository;
    private final FraudLogRepository fraudLogRepository;
    private final OrderRepository orderRepository;
    private final ReturnRequestRepository returnRequestRepository;

    @Transactional
    public int evaluateRiskScore(Order order) {
        int totalScore = 0;
        List<FraudRule> activeRules = fraudRuleRepository.findByActiveTrue();
        for (FraudRule rule : activeRules) {
            if (matches(rule.getRuleCode(), order)) {
                totalScore += rule.getScore();
                FraudLog log = new FraudLog();
                log.setOrder(order);
                log.setCustomer(order.getCustomer());
                log.setRule(rule);
                log.setScoreAdded(rule.getScore());
                log.setRemarks("Rule matched");
                fraudLogRepository.save(log);
            }
        }
        return totalScore;
    }

    public boolean isRisky(int score) {
        return score > FRAUD_THRESHOLD;
    }

    private boolean matches(String ruleCode, Order order) {
        return switch (ruleCode) {
            case "SAME_IP_3_ACCOUNTS" -> orderRepository.countByPlacedIpAndCreatedAtBetween(
                    order.getPlacedIp(),
                    LocalDateTime.now().minusDays(7),
                    LocalDateTime.now()) >= 3;
            case "TOO_MANY_COD_CANCELLATIONS" -> orderRepository.countByCustomerIdAndPaymentModeAndStatus(
                    order.getCustomer().getId(),
                    com.stockguard.common.enums.PaymentMode.COD,
                    com.stockguard.common.enums.OrderStatus.CANCELLED) >= 3;
            case "HIGH_RETURN_RATE" -> {
                long total = returnRequestRepository.countByCustomerId(order.getCustomer().getId());
                long approved = returnRequestRepository.countByCustomerIdAndStatus(
                        order.getCustomer().getId(), com.stockguard.common.enums.ReturnStatus.APPROVED);
                yield total > 0 && (approved * 100 / total) > 40;
            }
            case "TOO_MANY_ORDERS_SHORT_TIME" -> orderRepository.countByCustomerIdAndCreatedAtBetween(
                    order.getCustomer().getId(),
                    LocalDateTime.now().minusHours(2),
                    LocalDateTime.now()) >= 5;
            default -> throw new ResourceNotFoundException("Unknown fraud rule: " + ruleCode);
        };
    }
}
