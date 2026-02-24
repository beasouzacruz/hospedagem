package controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entities.FuncionarioEntity;
import services.FUncionarioService;

@RestController
@RequestMapping("/funcionarios")
public class FUncionarioController {

	@Autowired
	private FUncionarioService service;

	@GetMapping
	public ResponseEntity<List<FuncionarioEntity>> findAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<FuncionarioEntity> findById(@PathVariable Long id) {

		Optional<FuncionarioEntity> funcionario = service.findById(id);

		return funcionario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<FuncionarioEntity> save(@RequestBody FuncionarioEntity funcionario) {
		return ResponseEntity.ok(service.save(funcionario));
	}

	@PutMapping("/{id}")
	public ResponseEntity<FuncionarioEntity> update(@PathVariable Long id, @RequestBody FuncionarioEntity dados) {

		Optional<FuncionarioEntity> funcionario = service.update(id, dados);

		return funcionario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		if (service.delete(id)) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.notFound().build();
	}
}