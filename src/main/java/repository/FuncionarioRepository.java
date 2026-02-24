package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entities.FuncionarioEntity;

public interface FuncionarioRepository extends JpaRepository<FuncionarioEntity, Long> {

}