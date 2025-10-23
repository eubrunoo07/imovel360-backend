package com.eubrunoo07.imovel360.entities;

import com.eubrunoo07.imovel360.enums.Administrator;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sales_tb")
@Data
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column
    private String plan;
    @Column
    @Enumerated(EnumType.STRING)
    private Administrator administrator;
    @Column
    private BigDecimal credit;
    @Column
    private BigDecimal accession;
    @Column
    private Integer installmentQuantity;
    @Column
    private BigDecimal installmentValue;
    @Column
    private LocalDate initDate;
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;

}
