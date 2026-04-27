package com.stockguard.inventory;

import com.stockguard.common.entity.BaseEntity;
import com.stockguard.product.Product;
import com.stockguard.warehouse.Warehouse;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "inventory",
        uniqueConstraints = @UniqueConstraint(columnNames = {"warehouse_id", "product_id"})
)
public class Inventory extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "available_qty", nullable = false)
    private Integer availableQty = 0;
    @Column(name = "reserved_qty", nullable = false)
    private Integer reservedQty = 0;
    @Column(name = "damaged_qty", nullable = false)
    private Integer damagedQty = 0;
}
