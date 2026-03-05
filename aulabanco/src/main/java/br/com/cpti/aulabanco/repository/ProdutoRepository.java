package br.com.cpti.aulabanco.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cpti.aulabanco.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {

    

    
}
