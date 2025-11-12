package com.bankaiii.H_ecom.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    private String name;
    private String description;
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Temporal(TemporalType.DATE)
    private Date releaseDate;

    private boolean prodAvailable;
    private int stockQuantity;

    @OneToOne(mappedBy = "prod", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private ProdImage prodImage;

    public Prod(int id){
        this.id = id ;
    }
}
