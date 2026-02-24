package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.AposentoEntity;
import repository.AposentoRepository;

@Service
public class AposentoService {

	@Autowired
	private AposentoRepository repository;

	public List<AposentoEntity> findAll() {
		return repository.findAll();
	}

	public Optional<AposentoEntity> findById(Long id) {
		return repository.findById(id);
	}

	public AposentoEntity save(AposentoEntity aposento) {
		return repository.save(aposento);
	}

	public Optional<AposentoEntity> update(Long id, AposentoEntity dados) {

		Optional<AposentoEntity> optional = repository.findById(id);

		if (optional.isPresent()) {

			AposentoEntity aposento = optional.get();

			aposento.setValor(dados.getValor());
			aposento.setDescricao(dados.getDescricao());
			aposento.setNumero(dados.getNumero());

			return Optional.of(repository.save(aposento));
		}

		return Optional.empty();
	}

	public boolean delete(Long id) {

		Optional<AposentoEntity> optional = repository.findById(id);

		if (optional.isPresent()) {
			repository.deleteById(id);
			return true;
		}

		return false;
	}
}