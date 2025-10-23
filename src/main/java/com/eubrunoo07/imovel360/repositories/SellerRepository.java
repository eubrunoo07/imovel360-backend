package com.eubrunoo07.imovel360.repositories;

import com.eubrunoo07.imovel360.entities.Seller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SellerRepository extends JpaRepository<Seller, Long> {
    Page<Seller> findBySales(Integer sales, Pageable pageable);
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.seller.id = :sellerId")
    int countCustomersBySellerId(@Param("sellerId") Long sellerId);
}
