package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entities.AposentoEntity;

public interface AposentoRepository extends JpaRepository<AposentoEntity, Long> {

}