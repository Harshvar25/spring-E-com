package com.bankaiii.H_ecom.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne
    @JoinColumn(name = "product_id" , nullable = false)
    private Prod prod;

    private String name;
    private String type;

    @Lob
    @Column(columnDefinition = "BYTEA")
    @JdbcTypeCode((SqlTypes.BINARY))
    private byte[] data;
}
