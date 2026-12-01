package com.stock.Repo;

import com.stock.Entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepo extends JpaRepository<StockEntity, Integer> {
    void deleteByStockName(String stockName);
}
