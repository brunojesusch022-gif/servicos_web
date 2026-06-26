package api_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api_alunos.model.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
}