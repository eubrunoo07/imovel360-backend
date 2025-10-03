package com.eubrunoo07.imovel360.entities;


import com.eubrunoo07.imovel360.enums.DocumentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents_tb")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DocumentType documentType;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    //Propriedades do documento

    private String name;
    private String archiveType;
    private Long size;
    private LocalDateTime uploadDate;

    @Column
    @Lob
    private byte[] file;

}
