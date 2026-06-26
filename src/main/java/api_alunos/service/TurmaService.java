package api_alunos.service;

import java.util.List;
import org.springframework.stereotype.Service;

import api_alunos.model.Turma;
import api_alunos.repository.TurmaRepository;

@Service
public class TurmaService {

    private final TurmaRepository repository;

    public TurmaService(TurmaRepository repository) {
        this.repository = repository;
    }

    public List<Turma> listar() {
        return repository.findAll();
    }

    public Turma salvar(Turma turma) {
        return repository.save(turma);
    }

    public Turma buscar(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }
}