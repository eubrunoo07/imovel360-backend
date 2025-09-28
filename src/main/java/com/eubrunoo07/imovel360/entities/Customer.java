package com.eubrunoo07.imovel360.entities;

import com.eubrunoo07.imovel360.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
    private LocalDate bornDate;
    @Enumerated(EnumType.STRING)
    private CustomerStatus customerStatus;
    @Column
    private String observations;
    @Column
    private LocalDateTime registrationDate;
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;
    @ManyToOne
    @JoinColumn(name = "attendant_id")
    private Seller attendant;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Document> documents = new ArrayList<>();

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private QualityControl qualityControl;

}
