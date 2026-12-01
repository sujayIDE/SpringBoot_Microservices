package in.ashokit.dto;

import lombok.Data;

@Data
public class InventoryResponse {
    private String skuCode;
    private Boolean isInStock;
    private Integer quantity;
}
