package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozistore.model.Cliente;

/**
 * Acesso ao banco de dados para a entidade Cliente.
 * Ao estender JpaRepository, ganhamos automaticamente metodos como
 * save, findAll, findById, deleteById e existsById.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
