package com.eubrunoo07.imovel360.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents_tb")
@Data
public class QualityControl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String audioPath;
    private String audioType;
    private Long duration;
    private LocalDateTime uploadDate;

}
