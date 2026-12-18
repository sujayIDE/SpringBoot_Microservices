package in.ashokit.feign;

import in.ashokit.dto.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Component
@FeignClient(name = "INVENTORY-MS",fallback = InventoryClientFallback.class)
public interface InventoryClient {

    @GetMapping("/api/inventory/stock")
    public ResponseEntity<List<InventoryResponse>> checkStock(@RequestBody List<String> skuCode);
}
