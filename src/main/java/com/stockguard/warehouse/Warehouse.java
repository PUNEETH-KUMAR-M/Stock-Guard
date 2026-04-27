package com.stockguard.warehouse;

import com.stockguard.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "warehouses")
public class Warehouse extends BaseEntity {

    @Column(nullable = false)
    private String name;
    private String city;
    private String state;
    private String pincode;
    private String address;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;
}
