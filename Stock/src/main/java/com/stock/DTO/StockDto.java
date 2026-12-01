package com.stock.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StockDto {
    private Integer stockId;
    private String stockName;
    private String stockDescription;
    private BigDecimal stockPrice;
}
