package in.ashokit.controller;

import in.ashokit.dto.InventoryResponse;
import in.ashokit.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryRestController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/stock")
    public ResponseEntity<List<InventoryResponse>> isInStock(@RequestParam List<String> skuCodes)
    {
        List<InventoryResponse> inStock = inventoryService.isInStock(skuCodes);
        return new ResponseEntity<>(inStock, HttpStatus.OK);
    }
}
