package com.eubrunoo07.imovel360.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "qualitycontrol_tb")
@Data
public class QualityControl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "customer_id", unique = true) // 🔑 garante 1-para-1 no banco
    private Customer customer;

    private String contentType;
    private Long size;
    private String filename;
    private String audioPath;
    private String audioType;
    private Long duration;
    private LocalDateTime uploadDate;

    @Column
    @Lob
    private byte[] file;

}
