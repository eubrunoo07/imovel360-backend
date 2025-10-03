package com.eubrunoo07.imovel360.entities;

import com.eubrunoo07.imovel360.enums.CustomerStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clients_tb")
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String fullName;
    @Column
    private String telephone;
    @Column
    private String email;
    @Column
    private String cpf;
    @Column
    private String rg;
    @Column
    private BigDecimal liquidRent;
    @Column
    private BigDecimal totalCredit;
    @Column
    private BigDecimal liquidCredit;
    @Column
    private BigDecimal installmentsValue;
    @Column
    private LocalDate bornDate;
    @Enumerated(EnumType.STRING)
    private CustomerStatus customerStatus;
    @Column
    private String observations;
    @Column
    private LocalDateTime registrationDate;
    @Column
    private LocalDate scheduledDay;
    @Column
    private LocalTime scheduledTime;
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;
    @ManyToOne
    @JoinColumn(name = "attendant_id")
    private Seller attendant;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Document> documents = new ArrayList<>();

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JsonIgnore
    private QualityControl qualityControl;

}
