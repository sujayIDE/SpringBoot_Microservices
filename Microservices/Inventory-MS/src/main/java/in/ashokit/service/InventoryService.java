package in.ashokit.service;

import in.ashokit.dto.InventoryResponse;
import in.ashokit.entity.Inventory;
import in.ashokit.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<InventoryResponse> isInStock(List<String> skuCode)
    {
        List<Inventory> listInventory = inventoryRepository.findBySkuCodeIn(skuCode);
        List<InventoryResponse> listInventoryResponse = listInventory.stream()
                .map(inventory -> {
                    InventoryResponse inventoryResponse = new InventoryResponse();
                    inventoryResponse.setSkuCode(inventory.getSkuCode());
                    inventoryResponse.setIsInStock(inventory.getQuantity() > 0);
                    inventoryResponse.setQuantity(inventory.getQuantity());
                    return inventoryResponse;
                }).toList();
        return listInventoryResponse;
    }
}
