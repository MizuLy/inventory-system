package com.mizu.inventory.product.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductUpdateRequest {
  @Size(max = 255)
  @Pattern(regexp = ".*\\S.*", message = "must not be blank")
  private String productName;

  @Size(max = 500)
  private String description;

  @DecimalMin("0.00")
  private BigDecimal price;

  @Min(0)
  private Integer lowStockThreshold;

  private UUID categoryId;

  private UUID supplierId;
}
