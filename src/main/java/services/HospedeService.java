package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.HospedeEntity;
import repository.HospedeRepository;

@Service
public class HospedeService {

	@Autowired
	private HospedeRepository repository;

	public List<HospedeEntity> findAll() {
		return repository.findAll();
	}

	public Optional<HospedeEntity> findById(Long id) {
		return repository.findById(id);
	}

	public HospedeEntity save(HospedeEntity hospede) {
		return repository.save(hospede);
	}

	public Optional<HospedeEntity> update(Long id, HospedeEntity dados) {

		Optional<HospedeEntity> optional = repository.findById(id);

		if (optional.isPresent()) {

			HospedeEntity hospede = optional.get();

			hospede.setNome(dados.getNome());
			hospede.setCpf(dados.getCpf());
			hospede.setRg(dados.getRg());
			hospede.setTelefone(dados.getTelefone());

			return Optional.of(repository.save(hospede));
		}

		return Optional.empty();
	}

	public boolean delete(Long id) {

		Optional<HospedeEntity> optional = repository.findById(id);

		if (optional.isPresent()) {
			repository.deleteById(id);
			return true;
		}

		return false;
	}
}