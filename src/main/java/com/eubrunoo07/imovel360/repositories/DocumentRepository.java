package com.eubrunoo07.imovel360.repositories;

import com.eubrunoo07.imovel360.entities.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}
