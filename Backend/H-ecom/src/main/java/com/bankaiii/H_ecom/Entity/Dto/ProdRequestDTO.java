// Create a new file: ProdRequestDTO.java
package com.bankaiii.H_ecom.Dto; // You might need to create this package

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ProdRequestDTO {
    private String name;
    private String description;
    private BigDecimal price;
    private int brandId;         // <-- Use ID
    private int categoryId;      // <-- Use ID
    private Date releaseDate;
    private boolean prodAvailable;
    private int stockQuantity;
}