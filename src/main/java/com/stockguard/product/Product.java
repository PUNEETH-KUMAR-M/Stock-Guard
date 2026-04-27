package com.stockguard.product;

import com.stockguard.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String sku;
    @Column(nullable = false)
    private String name;
    private String category;
    private String brand;
    @Column(nullable = false)
    private BigDecimal price;
    private BigDecimal weight;
    @Column(name = "reorder_level", nullable = false)
    private Integer reorderLevel;
    @Column(name = "is_active", nullable = false)
    private boolean active = true;
}
