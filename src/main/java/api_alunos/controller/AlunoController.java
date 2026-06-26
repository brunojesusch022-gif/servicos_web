package api_alunos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api_alunos.dto.AlunoDTO;
import api_alunos.model.Aluno;
import api_alunos.service.AlunoService;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {

        this.service = service;

    }

    @GetMapping
    public ResponseEntity<List<Aluno>> listar() {

        return ResponseEntity.ok(
                service.listar());

    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.buscar(id));

    }

    @PostMapping
    public ResponseEntity<Aluno> criar(@RequestBody AlunoDTO dto) {
        return ResponseEntity.status(201).body(service.criarAluno(dto));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(
            @PathVariable Long id,
            @RequestBody AlunoDTO dto) {

        Aluno atual = service.buscar(id);

        atual.setNome(dto.getNome());
        atual.setEmail(dto.getEmail());
        atual.setMatricula(dto.getMatricula());
        atual.setIdade(dto.getIdade());
        atual.setAtivo(dto.getAtivo());

        return ResponseEntity.ok(service.salvar(atual));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(
            @PathVariable Long id) {

        service.remover(id);

        return ResponseEntity.noContent().build();

    }

}