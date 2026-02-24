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

import entities.HospedeEntity;
import services.HospedeService;

@RestController
@RequestMapping("/hospedes")
public class HospedeController {

	@Autowired
	private HospedeService service;

	@GetMapping
	public ResponseEntity<List<HospedeEntity>> findAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<HospedeEntity> findById(@PathVariable Long id) {

		Optional<HospedeEntity> hospede = service.findById(id);

		return hospede.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<HospedeEntity> save(@RequestBody HospedeEntity hospede) {
		return ResponseEntity.ok(service.save(hospede));
	}

	@PutMapping("/{id}")
	public ResponseEntity<HospedeEntity> update(@PathVariable Long id, @RequestBody HospedeEntity dados) {

		Optional<HospedeEntity> hospede = service.update(id, dados);

		return hospede.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		if (service.delete(id)) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.notFound().build();
	}
}