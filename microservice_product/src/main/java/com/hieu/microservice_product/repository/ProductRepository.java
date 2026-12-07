package com.hieu.microservice_product.repository;

import com.hieu.microservice_product.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,String>, JpaSpecificationExecutor<Product> {

    List<Product> findByIdIn(List<String> ids);
    List<String> id(String id);
    boolean existsByCategoryId(String categoryId);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p where p.id in :ids order by p.id")
    List<Product> findAllByIdForUpdate(@Param("ids") List<String> ids);


    @Modifying
    @Transactional
    @Query("""
            update Product p
            set p.quantityStock = p.quantityStock + :quantity
            where p.id = :id
            """)
    int increaseStock(@Param("id") String id, @Param("quantity") int quantity);

}
