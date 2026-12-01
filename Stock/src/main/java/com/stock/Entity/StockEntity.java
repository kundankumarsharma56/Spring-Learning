package com.stock.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "stock_item")
@Getter
@Setter
public class StockEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_id")
    private Integer stockId;
    @Column(name = "stock_name")
    private String stockName;
    @Column(name = "stock_description")
    private String stockDescription;
    @Column(name = "stock_price")
    private BigDecimal stockPrice;
    @Column(name = "stock_created_date")
    private LocalDateTime createdDateTime;
}
