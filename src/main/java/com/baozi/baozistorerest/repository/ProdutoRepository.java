package com.baozi.baozistorerest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.baozistorerest.model.Produto;

@Repository
public interface ProdutoRepository  extends JpaRepository <Produto, Long>{

}
