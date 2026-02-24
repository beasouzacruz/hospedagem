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

import entities.AposentoEntity;
import services.AposentoService;

@RestController
@RequestMapping("/aposentos")
public class AposentoController {

	@Autowired
	private AposentoService service;

	@GetMapping
	public ResponseEntity<List<AposentoEntity>> findAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AposentoEntity> findById(@PathVariable Long id) {

		Optional<AposentoEntity> aposento = service.findById(id);

		return aposento.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<AposentoEntity> save(@RequestBody AposentoEntity aposento) {
		return ResponseEntity.ok(service.save(aposento));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AposentoEntity> update(@PathVariable Long id, @RequestBody AposentoEntity dados) {

		Optional<AposentoEntity> aposento = service.update(id, dados);

		return aposento.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {

		if (service.delete(id)) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.notFound().build();
	}
}