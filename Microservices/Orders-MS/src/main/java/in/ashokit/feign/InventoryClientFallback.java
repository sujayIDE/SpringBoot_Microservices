package in.ashokit.feign;

import in.ashokit.dto.InventoryResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class InventoryClientFallback implements InventoryClient{
    @Override
    public ResponseEntity<List<InventoryResponse>> checkStock(List<String> skuCode) {
        return null;
    }
}
