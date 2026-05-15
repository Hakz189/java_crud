package com.skincareshop.repository;

import com.skincareshop.entity.ShopProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopProductRepository extends JpaRepository<ShopProduct, Long> {
    java.util.List<ShopProduct> findByIsFeaturedTrue();
}
