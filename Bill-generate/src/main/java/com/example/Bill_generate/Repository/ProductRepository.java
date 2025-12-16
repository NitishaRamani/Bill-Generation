package com.example.Bill_generate.Repository;

import com.example.Bill_generate.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

    public interface ProductRepository extends JpaRepository<Product,Integer>{

}
