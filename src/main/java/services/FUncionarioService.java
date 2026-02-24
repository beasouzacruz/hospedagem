package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.FuncionarioEntity;
import repository.FuncionarioRepository;

@Service
public class FUncionarioService {

	@Autowired
	private FuncionarioRepository repository;

	public List<FuncionarioEntity> findAll() {
		return repository.findAll();
	}

	public Optional<FuncionarioEntity> findById(Long id) {
		return repository.findById(id);
	}

	public FuncionarioEntity save(FuncionarioEntity funcionario) {
		return repository.save(funcionario);
	}

	public Optional<FuncionarioEntity> update(Long id, FuncionarioEntity dados) {

		Optional<FuncionarioEntity> optional = repository.findById(id);

		if (optional.isPresent()) {

			FuncionarioEntity funcionario = optional.get();

			funcionario.setNome(dados.getNome());
			funcionario.setCargo(dados.getCargo());
			funcionario.setSalario(dados.getSalario());
			funcionario.setCpf(dados.getCpf());
			funcionario.setTelefone(dados.getTelefone());

			return Optional.of(repository.save(funcionario));
		}

		return Optional.empty();
	}

	public boolean delete(Long id) {

		Optional<FuncionarioEntity> optional = repository.findById(id);

		if (optional.isPresent()) {
			repository.deleteById(id);
			return true;
		}

		return false;
	}
}