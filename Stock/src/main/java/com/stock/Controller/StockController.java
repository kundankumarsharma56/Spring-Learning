package com.stock.Controller;

import com.stock.DTO.StockDto;
import com.stock.Entity.StockEntity;
import com.stock.Repo.StockRepo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/stock-v1")
public class StockController {
    private final StockRepo stockRepo;

    public StockController(StockRepo stockRepo) {
        this.stockRepo = stockRepo;
    }


    // Display All Stock
    @GetMapping("/all-stock")
    public String getstock(Model model){
        List<StockEntity> stock = stockRepo.findAll();

        model.addAttribute("stock",stock);
        return "stock";
    }

    // Display from of Adding Stock
    @GetMapping("/stock-add")
    public String addStock(Model model){
        model.addAttribute("stockDto",new StockDto());
        return "add-stock";
    }

    // Save data in database
    @PostMapping("/save-data")
    public String SaveData(@ModelAttribute("stockDto") StockDto stockDto){
        StockEntity stockEntity = new StockEntity();

        stockEntity.setStockName(stockDto.getStockName());
        stockEntity.setStockDescription(stockDto.getStockDescription());
        stockEntity.setStockPrice(stockDto.getStockPrice());

        // This line Saving Data in Database
        stockRepo.save(stockEntity);

        return "redirect:/stock-v1/all-stock";
    }

    // Delete by StockName
    @PostMapping("/delet-by-name")
    public String DeleteByName(@RequestParam String stockName){
        stockRepo.deleteByStockName(stockName);
        return "redirect:/stock-v1/all-stock";
    }


    // Update in Existing Data
    @PostMapping("/update-data")
    public String updateStock(@ModelAttribute StockDto stockDto) {
        StockEntity entity = stockRepo.findById(stockDto.getStockId())
                .orElseThrow();
        entity.setStockName(stockDto.getStockName());
        entity.setStockDescription(stockDto.getStockDescription());
        entity.setStockPrice(stockDto.getStockPrice());
        stockRepo.save(entity);
        return "redirect:/stock-v1/all-stock";
    }
}
