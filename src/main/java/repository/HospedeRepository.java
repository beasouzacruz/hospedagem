package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entities.HospedeEntity;

public interface HospedeRepository extends JpaRepository<HospedeEntity, Long> {

}